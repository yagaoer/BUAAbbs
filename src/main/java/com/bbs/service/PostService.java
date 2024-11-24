package com.bbs.service;

import com.bbs.Result.PageResult;
import com.bbs.dto.*;
import com.bbs.entity.*;
import com.bbs.mapper.*;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.parser.ParserDelegator;
import java.io.File;
import java.io.StringReader;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class PostService {
    private static String uploadPathImg = "/root/img/";
    private static String imgUrl = "http://47.93.187.154:8082/imgview/";

    @Autowired
    private PostMapper postMapper;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private CommentMapper commentMapper;

    @Autowired
    private LikeMapper likeMapper;

    @Autowired
    private BookmarkMapper bookmarkMapper;

    public Integer createPost(CreatePostDto createPostDto) {
        // 帖子
        Post post = new Post();
        post.setUserId(createPostDto.getUserId());
        post.setPostArea(createPostDto.getPostArea());
        post.setPostType(createPostDto.getPostType());
        post.setPostTitle(createPostDto.getPostTitle());
        post.setCreatedAt(LocalDateTime.now());
        postMapper.insertPost(post);

        // 帖子-标签
        List<String> postTags = createPostDto.getPostTags();
        for (int i = 0; i < postTags.size(); i++) {
            PostTag postTag = new PostTag();
            postTag.setPostId(post.getPostId());
            postTag.setTag(postTags.get(i));
            postMapper.insertPostTag(postTag);
        }

        // 帖子-内容
        List<PostContentDto> postContentDtos = createPostDto.getPostContents();
        for (int i = 0; i < postContentDtos.size(); i++) {
            PostContent postContent = new PostContent();
            BeanUtils.copyProperties(postContentDtos.get(i), postContent);
            postContent.setPostId(post.getPostId());
            postMapper.insertPostContent(postContent);
        }
        return post.getPostId();
    }

    public List<Post> getPostsByTopicId(Long topicId) {
        return postMapper.findByTopicId(topicId);
    }

    public List<Post> searchPosts(String keyword, int page, int size) {
        int offset = (page - 1) * size;
        return postMapper.searchPosts(keyword, offset, size);
    }

    public PageResult getPosts(String postType, int postArea,
                               int pageNumber, int pageSize,
                               String tag, Integer userId) {
        // 固定页大小
        List<Post> posts = postMapper.pageQuery(postType, postArea, pageNumber, pageSize, tag, userId);
        List<PostDto> postDtos = getPostDtos(posts);
        return new PageResult(postMapper.countByTypeTagAreaUser(postType, tag, postArea, userId), postDtos);
    }

    public PageResult getHot(String postType, String hotType) {
        List<Post> posts = postMapper.searchAllPosts(postType);
        List<PostDto> postDtos = getPostDtos(posts);
        if (hotType.equals("like")) {
            postDtos.sort((o1, o2) -> Integer.compare(o2.getPostLikeNum(), o1.getPostLikeNum()));
        } else if (hotType.equals("bookmark")) {
            postDtos.sort((o1, o2) -> Integer.compare(o2.getPostBookmarkNum(), o1.getPostBookmarkNum()));
        } else if (hotType.equals("comment")) {
            postDtos.sort((o1, o2) -> Integer.compare(o2.getPostCommentNum(), o1.getPostCommentNum()));
        } else {
            postDtos.sort((o1, o2) -> Integer.compare(o2.getPostLikeNum() + o2.getPostBookmarkNum() + o2.getPostCommentNum()
                    , o1.getPostLikeNum() + o1.getPostBookmarkNum() + o1.getPostCommentNum()));
        }
        return new PageResult(postDtos.size(), postDtos);
    }

    public List<PostDto> getPostDtos(List<Post> posts) {
        List<PostDto> postDtos = new ArrayList<>();

        for (int i = 0; i < posts.size(); i++) {
            // postId postTitle postPublishDate;
            Post post = posts.get(i);
            PostDto postDto = new PostDto();
            postDto.setPostId(post.getPostId());
            postDto.setPostTitle(post.getPostTitle());
            postDto.setPostPublishDate(post.getCreatedAt());

            // postAuthorDto
            AuthorDto authorDto = new AuthorDto();
            User user = userMapper.findById(post.getUserId());
            authorDto.setAvatar(user.getAvatar());
            authorDto.setName(user.getUsername());
            postDto.setPostAuthor(authorDto);

            // postTags
            List<String> postTags = postMapper.searchPostTags(post.getPostId());
            postDto.setPostTags(postTags);

            // postSummary
            List<PostContentDto> postContentDtos = postMapper.searchPostContents(post.getPostId());
            if (postContentDtos.size() != 0) {
                String type = postContentDtos.get(0).getType();
                String data = postContentDtos.get(0).getData();
                if (type.equals("text")) {
//                    String regx = "(<.+?>)|(</.+?>)";
//                    String res = data;
//                    Matcher matcher = Pattern.compile(regx).matcher(res);
//                    while (matcher.find()) {
//                        // 替换图片
//                        res = matcher.replaceAll("").replace(" ", "");
//                    }
                    String res = removeHtmlTags(data);
                    if (res.length() > 20) {
                        postDto.setPostSummary(data.substring(0, 20) + "...");
                    } else {
                        postDto.setPostSummary(res + "...");
                    }
                } else {
                    postDto.setPostSummary("[图片]");
                }
            }

            // postCommentNum postLikeNum postBookmarkNum
            postDto.setPostCommentNum(commentMapper.countByPostId(postDto.getPostId()));
            postDto.setPostLikeNum(likeMapper.countByPostId(postDto.getPostId()));
            postDto.setPostBookmarkNum(bookmarkMapper.countByPostId(postDto.getPostId()));
            postDtos.add(postDto);
        }
        return postDtos;
    }

    public PostDetailDto getPostDetailById(Integer postId, Integer userId) {
        Post post = postMapper.searchPostById(postId);

        // postId postTitle postPublishDate;
        PostDetailDto postDetailDto = new PostDetailDto();
        postDetailDto.setPostId(post.getPostId());
        postDetailDto.setPostTitle(post.getPostTitle());
        postDetailDto.setPostPublishDate(post.getCreatedAt());

        // postAuthorDto
        AuthorDto postAuthor = new AuthorDto();
        User postUser = userMapper.findById(post.getUserId());
        postAuthor.setAvatar(postUser.getAvatar());
        postAuthor.setName(postUser.getUsername());
        postDetailDto.setPostAuthor(postAuthor);

        // postTags
        List<String> postTags = postMapper.searchPostTags(post.getPostId());
        postDetailDto.setPostTags(postTags);

        // postCommentNum postLikeNum postBookmarkNum
        postDetailDto.setPostCommentNum(commentMapper.countByPostId(postId));
        postDetailDto.setPostLikeNum(likeMapper.countByPostId(postId));
        postDetailDto.setPostBookmarkNum(bookmarkMapper.countByPostId(postId));

        // isLiked isBookmarked
        LikeBookmarkDto likeDto = likeMapper.selectRecord(userId, postId);
        LikeBookmarkDto bookmarkDto = bookmarkMapper.selectRecord(userId, postId);
        postDetailDto.setIsLiked(likeDto != null);
        postDetailDto.setIsBookmarked(bookmarkDto != null);

        // postContents
        List<PostContentDto> postContentDtos = postMapper.searchPostContents(post.getPostId());
        postDetailDto.setPostContents(postContentDtos);

        // comments
        List<Comment> comments = commentMapper.searchComments(post.getPostId());
        List<CommentDto> commentDtos = new ArrayList<>();
        for (Comment comment : comments) {
            CommentDto commentDto = new CommentDto();
            // cmtId cmtContent cmtPublishDate
            commentDto.setCmtId(comment.getCommentId());
            commentDto.setCmtContent(commentDto.getCmtContent());
            commentDto.setCmtPublishDate(comment.getCreatedAt());
            // cmtAuthor
            AuthorDto cmtAuthor = new AuthorDto();
            User cmtUser = userMapper.findById(comment.getUserId());
            cmtAuthor.setAvatar(cmtUser.getAvatar());
            cmtAuthor.setName(cmtUser.getUsername());
            commentDto.setCmtAuthor(cmtAuthor);

            commentDtos.add(commentDto);
        }
        postDetailDto.setComments(commentDtos);
        return postDetailDto;
    }

    public PageResult getTags(Integer userId, int pageNumber, int pageSize) {
        List<TagDto> tagDtos = new ArrayList<>();
        List<String> tags = postMapper.searchAllTagsPage(pageNumber, pageSize);

        for (int i = 0; i < tags.size(); i++) {
            TagDto tagDto = new TagDto();
            tagDto.setTag(tags.get(i));
            tagDto.setTagPersonNum(userMapper.countTagFocus(tags.get(i)));
            UserTagDto userTagDto = userMapper.selectRecord(userId, tags.get(i));
            tagDto.setIsFocus(userTagDto != null);
            tagDtos.add(tagDto);
        }
        return new PageResult(postMapper.countTags(), tagDtos);
    }

    public PageResult getTagsHot(Integer userId) {
        List<TagDto> tagDtos = new ArrayList<>();
        List<String> tags = postMapper.searchAllTags();

        for (int i = 0; i < tags.size(); i++) {
            TagDto tagDto = new TagDto();
            tagDto.setTag(tags.get(i));
            tagDto.setTagPersonNum(userMapper.countTagFocus(tags.get(i)));
            UserTagDto userTagDto = userMapper.selectRecord(userId, tags.get(i));
            tagDto.setIsFocus(userTagDto != null);
            tagDtos.add(tagDto);
        }
        tagDtos.sort((o1, o2) -> Integer.compare(o2.getTagPersonNum(), o1.getTagPersonNum()));
        return new PageResult(postMapper.countTags(), tagDtos);
    }

    public CommentDto createComment(CreateCommentDto createCommentDto) {
        Comment comment = new Comment();
        // postId userId content createdAt
        comment.setPostId(createCommentDto.getPostId());
        comment.setUserId(createCommentDto.getCmtAuthorId());
        comment.setContent(createCommentDto.getContent());
        comment.setCreatedAt(LocalDateTime.now());
        postMapper.insertComment(comment);

        CommentDto commentDto = new CommentDto();
        // cmtId cmtContent cmtPublishDate
        commentDto.setCmtId(comment.getCommentId());
        commentDto.setCmtContent(comment.getContent());
        commentDto.setCmtPublishDate(comment.getCreatedAt());
        // cmtAuthor
        AuthorDto cmtAuthor = new AuthorDto();
        User cmtUser = userMapper.findById(comment.getUserId());
        cmtAuthor.setAvatar(cmtUser.getAvatar());
        cmtAuthor.setName(cmtUser.getUsername());
        commentDto.setCmtAuthor(cmtAuthor);

        return commentDto;
    }

    public static String removeHtmlTags(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }
        StringBuilder result = new StringBuilder();
        HTMLEditorKit.ParserCallback callback = new HTMLEditorKit.ParserCallback() {
            @Override
            public void handleText(char[] data, int pos) {
                result.append(new String(data));
            }
        };
        try {
            new ParserDelegator().parse(new StringReader(input), callback, false);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result.toString();
    }

    public PageResult find(String findType, String target) {
        if (findType.equals("post") || findType.equals("problem")) {
            List<Post> posts = postMapper.pageQuery(findType, 0, 0, 0, null, null);
            List<PostDto> postDtos = getPostDtos(posts);
            postDtos.removeIf(postDto -> !postDto.getPostTitle().contains(target));
            return new PageResult(postDtos.size(), postDtos);
        } else if (findType.equals("user")) {
            List<User> users = userMapper.findAll();
            users.removeIf(user -> !user.getUsername().contains(target));
            for (int i = 0; i < users.size(); i++) {
                users.get(i).setPassword("");
            }
            return new PageResult(users.size(), users);
        } else {
            return new PageResult(0, null);
        }
    }

    public static String uploadFile(MultipartFile file) {
        try {
            if (file != null) {
                String fileName = System.currentTimeMillis() + file.getOriginalFilename();
                String upload_file_dir= uploadPathImg;//注意这里需要添加目录信息
                String destFileName =  uploadPathImg +fileName;
                //4.第一次运行的时候，这个文件所在的目录往往是不存在的，这里需要创建一下目录（创建到了webapp下uploaded文件夹下）
                File upload_file_dir_file = new File(upload_file_dir);
                if (!upload_file_dir_file.exists()) {
                    upload_file_dir_file.mkdirs();
                }
                //5.把浏览器上传的文件复制到希望的位置
                File targetFile = new File(upload_file_dir_file, fileName);
                file.transferTo(targetFile);
                return imgUrl + fileName;
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return "error";
    }
}
