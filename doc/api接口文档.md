# 后端 API 接口文档

## 1. 项目概览

- 后端服务地址：`http://localhost:1314`
- 数据库：`ripped`
- 用户表：`user`
- 后端入口：`com.ripped.AdminApplication`
- 用户控制器：`com.ripped.controller.UserController`
- 统一响应对象：`com.ripped.utils.Res`
- 本次文档只基于现有后端代码整理，不修改后端代码。

## 2. 通用响应结构

后端所有用户接口返回 `Res` 对象，JSON 字段如下：

| 字段 | 类型 | 说明 |
| --- | --- | --- |
| code | Number | 状态码，`200` 表示成功，`500` 表示失败 |
| msg | String | 响应提示信息 |
| date | Any | 响应数据。注意：后端字段名为 `date`，不是 `data` |

示例：

```json
{
  "code": 200,
  "msg": "success",
  "date": []
}
```

## 3. 用户模型

后端实体：`com.ripped.entity.User`

| 字段 | 类型 | 必填 | 说明 |
| --- | --- | --- | --- |
| userId | Number | 修改、删除时必填 | 用户主键，对应数据库字段 `user_id`，自增 |
| username | String | 登录、注册、新增时必填 | 用户名 |
| password | String | 登录、注册、新增、修改时必填 | 密码 |

## 4. 接口列表

### 4.1 用户登录

- URL：`/login`
- Method：`POST` 或 `GET`，前端建议使用 `POST`
- Content-Type：`application/x-www-form-urlencoded`

请求参数：

| 参数 | 类型 | 必填 | 说明 |
| --- | --- | --- | --- |
| username | String | 是 | 用户名 |
| password | String | 是 | 密码 |

请求示例：

```http
POST http://localhost:1314/login
Content-Type: application/x-www-form-urlencoded

username=admin&password=123456
```

成功响应：

```json
{
  "code": 200,
  "msg": "Success",
  "date": null
}
```

失败响应：

```json
{
  "code": 500,
  "msg": "Failure",
  "date": null
}
```

### 4.2 用户注册 / 新增用户

- URL：`/register`
- Method：`POST` 或 `GET`，前端建议使用 `POST`
- Content-Type：`application/x-www-form-urlencoded`

请求参数：

| 参数 | 类型 | 必填 | 说明 |
| --- | --- | --- | --- |
| username | String | 是 | 用户名 |
| password | String | 是 | 密码 |

请求示例：

```http
POST http://localhost:1314/register
Content-Type: application/x-www-form-urlencoded

username=test&password=123456
```

成功响应：

```json
{
  "code": 200,
  "msg": "success",
  "date": null
}
```

### 4.3 查询用户列表

- URL：`/userList`
- Method：`GET`

请求参数：无

请求示例：

```http
GET http://localhost:1314/userList
```

成功响应：

```json
{
  "code": 200,
  "msg": "success",
  "date": [
    {
      "userId": 1,
      "username": "admin",
      "password": "123456"
    }
  ]
}
```

说明：当前后端未提供服务端分页和模糊搜索参数。前端应先调用 `/userList` 获取完整列表，再在前端完成关键字过滤和分页展示。

### 4.4 修改用户

- URL：`/updUser`
- Method：`POST` 或 `GET`，前端建议使用 `POST`
- Content-Type：`application/x-www-form-urlencoded`

请求参数：

| 参数 | 类型 | 必填 | 说明 |
| --- | --- | --- | --- |
| userId | Number | 是 | 用户 ID |
| username | String | 是 | 用户名 |
| password | String | 是 | 密码 |

请求示例：

```http
POST http://localhost:1314/updUser
Content-Type: application/x-www-form-urlencoded

userId=1&username=admin&password=654321
```

成功响应：

```json
{
  "code": 200,
  "msg": "success",
  "date": null
}
```

### 4.5 删除用户

- URL：`/delUser`
- Method：`POST` 或 `GET`，前端建议使用 `POST`
- Content-Type：`application/x-www-form-urlencoded`

请求参数：

| 参数 | 类型 | 必填 | 说明 |
| --- | --- | --- | --- |
| userId | Number | 是 | 用户 ID |

请求示例：

```http
POST http://localhost:1314/delUser
Content-Type: application/x-www-form-urlencoded

userId=1
```

成功响应：

```json
{
  "code": 200,
  "msg": "success",
  "date": null
}
```

## 5. 前端接入约定

- 前端基础地址统一使用：`http://localhost:1314`
- 表单提交统一使用 `Qs.stringify(form)`，请求头使用 `application/x-www-form-urlencoded`
- 判断请求是否成功统一使用：`res.data.code === 200`
- 列表数据读取字段为：`res.data.date`
- 用户分页和模糊搜索由前端完成，不依赖新增后端接口。

## 6. 已发现的后端限制

1. 当前后端没有登录态、Token 或 Session 校验接口，前端只能做页面级跳转和本地登录标记。
2. 当前后端没有服务端分页和模糊搜索接口，前端已采用本地分页与搜索保证页面功能完整。
3. 当前后端没有用户名重复校验接口，注册重复用户名时以后端数据库/插入结果为准。
4. 删除接口控制器接收 `User` 对象并传给 `deleteById`，如果运行环境中删除失败，需要后端将 `deleteById(user)` 调整为 `deleteById(user.getUserId())`。本次按要求不修改后端代码。
