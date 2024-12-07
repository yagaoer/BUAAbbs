## 修改

### 举报 帖子/问题/用户/评论

- **接口路径**: `/posts/addReport`

```json
{
  "reportType": "user", // 字符串， 可以举报的类型 post/problem/user/comment
  "targetId": "1",     // 被举报者的id  post_id/comment_id...
  "userId": "1",       // 举报人id，userId
  "reason": "2",       // 举报原因，前端设计类型，为0时查询全部原因，和post_area类似
  "message": "试试别的原因" // 详细信息
}
```
```json
{
    "code": 200,
    "message": "举报成功",
    "data": 7
}
```



### 分页查看被举报的所有帖子/问题/用户

- **URL**: `/posts/getReport/{reportType}/{reason}/{pageNumber}/{pageSize}`
- 支持根据 reportType、reason筛选，支持分页，reason为0查询全部原因。类型不同，不好兼容，就分开查询吧
返回对应类型的列表，根据report_id查看举报详情
```json
"code": 200,
    "message": "操作成功",
    "data": {
        "total": 2,
        "records": [
            {
                "postId": 67,
                "postTitle": "举报帖子一下试试呢？",
                "postAuthor": {
                    "avatar": "http://47.93.187.154:8082/imgview/1732460142951组长.jpg",
                    "name": "组长",
                    "id": 1
                },
                "postPublishDate": "2024-12-07T23:16:34",
                "postTags": [
                    "tag1",
                    "tag2",
                    "tag3",
                    "tag4"
                ],
                "postSummary": "String...",
                "postCommentNum": 0,
                "postLikeNum": 0,
                "postBookmarkNum": 0
            },
            {
                "postId": 66,
                "postTitle": "测试一下举报功能",
                "postAuthor": {
                    "avatar": "http://47.93.187.154:8082/imgview/1732460142951组长.jpg",
                    "name": "组长",
                    "id": 1
                },
                "postPublishDate": "2024-12-07T23:13:53",
                "postTags": [
                    "tag1",
                    "tag2",
                    "tag3",
                    "tag4"
                ],
                "postSummary": "String...",
                "postCommentNum": 2,
                "postLikeNum": 0,
                "postBookmarkNum": 0
            }
        ]
    }
```


### 根据id查看详细举报信息/问题/用户

- **URL**: `/posts/getReportDetail/{reportId}`
- 根据report_id查看举报详情，区别就是能看见举报的其他信息，并且帖子类举报能看见帖子的详细信息，是否点赞喜欢统一置为false，给root看
```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "reportId": 1,
    "reportType": "problem",
    "reportTarget": {
      "postId": 66,
      "postTitle": "测试一下举报功能",
      "postAuthor": {
        "avatar": "http://47.93.187.154:8082/imgview/1732460142951组长.jpg",
        "name": "组长",
        "id": 1
      },
      "postPublishDate": "2024-12-07T23:13:53",
      "postTags": [
        "tag1",
        "tag2",
        "tag3",
        "tag4"
      ],
      "postCommentNum": 2,
      "postLikeNum": 0,
      "postBookmarkNum": 0,
      "isLiked": false,
      "isBookmarked": false,
      "postContents": [
        {
          "type": "text",
          "data": "String"
        },
        {
          "type": "image",
          "data": "String"
        }
      ],
      "comments": [
        {
          "cmtId": 101,
          "cmtContent": "我是一条违规评论，请举报我again！！！",
          "cmtPublishDate": "2024-12-07T23:19:09",
          "cmtAuthor": {
            "avatar": "http://47.93.187.154:8082/imgview/1732460142951组长.jpg",
            "name": "组长",
            "id": 1
          }
        },
        {
          "cmtId": 100,
          "cmtContent": "我是一条违规评论，请举报我",
          "cmtPublishDate": "2024-12-07T23:18:57",
          "cmtAuthor": {
            "avatar": "http://47.93.187.154:8082/imgview/1732460142951组长.jpg",
            "name": "组长",
            "id": 1
          }
        }
      ]
    },
    "reporter": {
      "avatar": "http://47.93.187.154:8082/imgview/1732460142951组长.jpg",
      "name": "组长",
      "id": 1
    },
    "reason": 1,
    "message": "测试一下举报问题",
    "createdAt": "2024-12-07T23:15:19"
  }
}
```


### 删除用户

前端会控制权限（（

- **请求方式**: POST

- **URL**: `/users/delete/{userId}`

- **请求参数**:
  "postId": "Int"

