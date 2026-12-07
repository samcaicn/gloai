package com.yunke.repository.db;
 class AppDB_Impl$1 extends androidx.room.RoomOpenHelper$Delegate {
    final synthetic com.yunke.repository.db.AppDB_Impl this$0;

    AppDB_Impl$1(com.yunke.repository.db.AppDB_Impl p1, int p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void createAllTables(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("CREATE TABLE IF NOT EXISTS `task_add_friend_table` (`addFriendId` INTEGER NOT NULL, `taskKey` TEXT, `friendKey` TEXT, `securityFriendKey` TEXT, `friendCompany` TEXT, `friendPhone` TEXT, `message` TEXT, `remark` TEXT, `label` TEXT, `detail` TEXT, `status` TEXT, `push_status` INTEGER NOT NULL, `createTime` INTEGER NOT NULL, `executeTime` INTEGER NOT NULL, PRIMARY KEY(`addFriendId`))");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `wechat_friend_information_table` (`id` TEXT, `userId` TEXT NOT NULL, `userWxId` TEXT NOT NULL, `friendWxId` TEXT NOT NULL, `friendPhone` TEXT, `friendHeaderUrl` TEXT, `avatarLocalPath` TEXT, `avatarUpdateTime` INTEGER, `avatarSyncTime` INTEGER, `friendNickName` TEXT, `friendRemark` TEXT, `friendPhoneRemark` TEXT, `friendSex` INTEGER, `friendArea` TEXT, `friendDesc` TEXT, `source` INTEGER, `channel` INTEGER, `remark` TEXT, `labelNames` TEXT, `createTime` INTEGER, `updateTime` INTEGER, `syncTime` INTEGER, `localCommunicationTime` INTEGER, `companyWechat` INTEGER, `communicationStatus` INTEGER, `salesProgressStr` TEXT, `contactResultsStr` TEXT, `personalWechat` TEXT, `top` INTEGER NOT NULL, `star` INTEGER, PRIMARY KEY(`userId`, `userWxId`, `friendWxId`))");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_wechat_friend_information_table_friendWxId` ON `wechat_friend_information_table` (`friendWxId`)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `wechat_friend_label_table` (`userId` TEXT NOT NULL, `userWxId` TEXT NOT NULL, `friendWxId` TEXT NOT NULL, `labelName` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER, `startLabel` INTEGER, `backgroundColor` TEXT, PRIMARY KEY(`userId`, `userWxId`, `friendWxId`, `labelName`))");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `address_book_friend_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `friendNickName` TEXT, `friendArea` TEXT, `friendRemark` TEXT, `friendSex` INTEGER NOT NULL, `friendPhoneRemark` TEXT, `avatarLocalPath` TEXT)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `Wechat_friend_operation_record_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `userId` TEXT NOT NULL, `userWxId` TEXT NOT NULL, `friendWxId` TEXT NOT NULL, `type` INTEGER, `salesProgressId` TEXT, `contactResultsId` TEXT, `remark` TEXT, `communicationTime` INTEGER, `companyWechat` INTEGER, `syncTime` INTEGER)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_Wechat_friend_operation_record_table_friendWxId` ON `Wechat_friend_operation_record_table` (`friendWxId`)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `task_tiktok_add_friends_table` (`tikTokId` TEXT NOT NULL, `tikTokName` TEXT NOT NULL, `customerTikTokId` TEXT NOT NULL, `customerTikTokName` TEXT NOT NULL, `customerPhone` TEXT NOT NULL, `customerRemark` TEXT NOT NULL, `jdPinCode` TEXT NOT NULL, `jdAccountType` TEXT NOT NULL, `status` INTEGER NOT NULL, PRIMARY KEY(`customerPhone`))");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `task_result_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `result` TEXT NOT NULL, `pushState` INTEGER NOT NULL, `createTime` INTEGER NOT NULL)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `task_timeout_retry_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `userId` TEXT NOT NULL, `taskType` TEXT, `taskCompleteBodyJson` TEXT, `retryCount` INTEGER, `taskKey` TEXT, `taskFriendKey` TEXT)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `input_add_person_tab` (`userId` TEXT NOT NULL, `friendKey` TEXT NOT NULL, `createTime` INTEGER, `state` INTEGER NOT NULL, PRIMARY KEY(`userId`, `friendKey`))");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `phone_address_book_table` (`phone` TEXT NOT NULL, `name` TEXT, `state` INTEGER NOT NULL, `createTime` INTEGER, PRIMARY KEY(`phone`))");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `chat_gpt_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `message` TEXT NOT NULL, `userId` TEXT, `type` INTEGER NOT NULL, `createTime` INTEGER, `key` TEXT NOT NULL)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `wxz_config_table` (`config` TEXT NOT NULL, PRIMARY KEY(`config`))");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `auto_reply_group_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `groupName` TEXT NOT NULL, `startTime` INTEGER NOT NULL, `endTime` INTEGER NOT NULL, `wechatLabel` TEXT NOT NULL, `suffix` TEXT NOT NULL, `count` INTEGER NOT NULL, `messageSwitch` INTEGER, `createTime` INTEGER, `updateTime` INTEGER, `sendTime` INTEGER, `library` INTEGER, `largeLanguageModel` INTEGER, `pid` TEXT, `source` TEXT)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `auto_reply_keywords_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `groupId` INTEGER NOT NULL, `accurateWords` TEXT NOT NULL, `fuzzyWords` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `auto_reply_message_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `groupId` INTEGER NOT NULL, `message` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `auto_send_friends_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `friendName` TEXT NOT NULL, `sendDate` INTEGER)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `task_queue_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `taskKey` TEXT NOT NULL, `taskType` TEXT NOT NULL, `taskEntity` TEXT NOT NULL, `sendPeople` TEXT)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `auto_reply_keys_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `groupId` INTEGER NOT NULL, `matchModel` INTEGER NOT NULL, `key` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_auto_reply_keys_table_userId_key_matchModel` ON `auto_reply_keys_table` (`userId`, `key`, `matchModel`)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `ai_sns_interaction_model` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `md5` TEXT NOT NULL, `wxNickName` TEXT NOT NULL, `content` TEXT NOT NULL, `createTime` INTEGER, `reply` TEXT NOT NULL, `like` TEXT NOT NULL, `replyTime` INTEGER, `status` TEXT NOT NULL)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_ai_sns_interaction_model_userId_md5` ON `ai_sns_interaction_model` (`userId`, `md5`)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `msg_keyword_model` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `combinationMsg` TEXT NOT NULL, `screenshotTime` INTEGER, `roomid` TEXT, `toNickName` TEXT, `userWxNickName` TEXT, `customerWxNickName` TEXT, `message` TEXT NOT NULL, `type` INTEGER NOT NULL, `packageName` TEXT NOT NULL, `keyword` TEXT NOT NULL, `scriptLibraryId` TEXT NOT NULL)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `script_library_group` (`id` TEXT NOT NULL, `userId` TEXT NOT NULL, `name` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER, PRIMARY KEY(`id`))");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `script_library_keys` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `groupId` TEXT NOT NULL, `key` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER, FOREIGN KEY(`groupId`) REFERENCES `script_library_group`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_script_library_keys_groupId` ON `script_library_keys` (`groupId`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_script_library_keys_key` ON `script_library_keys` (`key`)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `script_library_content` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `groupId` TEXT NOT NULL, `content` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER, FOREIGN KEY(`groupId`) REFERENCES `script_library_group`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_script_library_content_groupId` ON `script_library_content` (`groupId`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_script_library_content_content` ON `script_library_content` (`content`)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `toker_tiktok_avatar_table` (`tiktokId` TEXT NOT NULL, `imgPath` TEXT NOT NULL, `url` TEXT NOT NULL, `createTime` INTEGER, `uploadTime` INTEGER, PRIMARY KEY(`tiktokId`))");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `toker_tiktok_locality_look_history_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `uid` TEXT NOT NULL, `key` TEXT NOT NULL, `name` TEXT NOT NULL, `comment` TEXT NOT NULL, `time` TEXT NOT NULL, `likeNumber` TEXT NOT NULL, `collectNumber` TEXT NOT NULL, `commentNumber` TEXT NOT NULL, `shareNumber` TEXT NOT NULL)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `toker_tiktok_send_private_history_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `uid` TEXT NOT NULL, `key` TEXT NOT NULL, `name` TEXT NOT NULL)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `toker_tiktok_label_history_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `isAuth` INTEGER NOT NULL, `isDefault` INTEGER NOT NULL, `type` INTEGER NOT NULL, `isDelete` INTEGER NOT NULL, `isSort` INTEGER NOT NULL, `materialCount` INTEGER NOT NULL, `isChoose` INTEGER NOT NULL, `chooseType` TEXT NOT NULL)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `xiao_hong_shu_avatar_table` (`tiktokId` TEXT NOT NULL, `imgPath` TEXT NOT NULL, `url` TEXT NOT NULL, `createTime` INTEGER, `uploadTime` INTEGER, PRIMARY KEY(`tiktokId`))");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `pending_tasks_table` (`taskKey` TEXT NOT NULL, `userId` TEXT NOT NULL, `taskType` TEXT NOT NULL, `taskName` TEXT NOT NULL DEFAULT \'\', `taskEntity` TEXT NOT NULL, `sendPeople` TEXT, `updateTime` INTEGER, `taskStatus` TEXT, `isCondition` TEXT, `taskTypeQ` TEXT, `failCount` INTEGER NOT NULL, `executeCount` INTEGER NOT NULL DEFAULT 0, `superiorLimitTime` INTEGER, `isGetComment` INTEGER NOT NULL DEFAULT 0, `wechatId` TEXT NOT NULL DEFAULT \'\', PRIMARY KEY(`taskKey`))");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `app_instance_model` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `categoryName` TEXT NOT NULL, `account` TEXT NOT NULL, `name` TEXT NOT NULL, `avatarUrl` TEXT NOT NULL, `updateTime` INTEGER NOT NULL, `errorType` INTEGER NOT NULL, `index` INTEGER NOT NULL, `select` INTEGER NOT NULL)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_app_instance_model_categoryName` ON `app_instance_model` (`categoryName`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_app_instance_model_account` ON `app_instance_model` (`account`)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `open_more_hosting_setting_model` (`key` TEXT NOT NULL, `taskKey` TEXT NOT NULL, `userId` TEXT NOT NULL, `taskType` TEXT NOT NULL, `taskEntity` TEXT NOT NULL, `sendPeople` TEXT, `updateTime` INTEGER, `eachExecutionInterval` INTEGER, `performRestrictionsEachTime` INTEGER NOT NULL, `maximumDailyLimit` INTEGER NOT NULL, `totalExecutionsTodayNumber` INTEGER NOT NULL, `nowDate` INTEGER, `taskExpirationTime` INTEGER, `chooseAppIndex` INTEGER NOT NULL, `toDayStartNumber` INTEGER NOT NULL, `appId` TEXT NOT NULL, `taskStartType` INTEGER NOT NULL, PRIMARY KEY(`key`))");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `aggregate_chat_table` (`chatId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT, `id` TEXT, `pushType` TEXT NOT NULL, `friendType` INTEGER, `wechatType` INTEGER, `logId` TEXT NOT NULL, `msgId` TEXT NOT NULL DEFAULT \'\', `isSend` INTEGER NOT NULL, `sendStatus` INTEGER NOT NULL, `updateTime` INTEGER, `failuresNumber` INTEGER NOT NULL, `isOnlyAuto` INTEGER NOT NULL, `cusWxId` TEXT, `cusWxAlias` TEXT, `cusPhone` TEXT, `cusRemark` TEXT, `cusNickName` TEXT, `userWxId` TEXT, `userWxAlias` TEXT, `userWxName` TEXT, `quoteMessageNickName` TEXT NOT NULL DEFAULT \'\', `quoteMessageCompanyNickName` TEXT NOT NULL DEFAULT \'\', `quoteInfo` TEXT NOT NULL DEFAULT \'\', `sendName` TEXT NOT NULL DEFAULT \'\', `sendCompanyName` TEXT NOT NULL DEFAULT \'\', `msgContentList` TEXT, `index` INTEGER NOT NULL)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_aggregate_chat_table_isSend` ON `aggregate_chat_table` (`isSend`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_aggregate_chat_table_userId` ON `aggregate_chat_table` (`userId`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_aggregate_chat_table_id` ON `aggregate_chat_table` (`id`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_aggregate_chat_table_pushType` ON `aggregate_chat_table` (`pushType`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_aggregate_chat_table_failuresNumber` ON `aggregate_chat_table` (`failuresNumber`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_aggregate_chat_table_isOnlyAuto` ON `aggregate_chat_table` (`isOnlyAuto`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_aggregate_chat_table_msgId` ON `aggregate_chat_table` (`msgId`)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `gpt_chat_history_table` (`id` TEXT NOT NULL, `userId` TEXT, `chat` TEXT, `updateDate` INTEGER, PRIMARY KEY(`id`))");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `functional_frequency_table` (`key` TEXT NOT NULL, `addFriendSwitch` INTEGER NOT NULL, `addFriendCountDay` INTEGER NOT NULL, `addFriendCountBatch` INTEGER NOT NULL, `addFriendBatchSearchCount` INTEGER NOT NULL DEFAULT 0, `addFriendBatchIntervalLeft` INTEGER NOT NULL, `addFriendBatchIntervalRight` INTEGER NOT NULL, `autoVerifySwitch` INTEGER NOT NULL, `autoVerifyCountDay` INTEGER NOT NULL, `batchMsgSwitch` INTEGER NOT NULL, `batchMsgCountDay` INTEGER NOT NULL, `batchMsgCountHour` INTEGER NOT NULL, `batchMsgIntervalLeft` INTEGER NOT NULL, `batchMsgIntervalRight` INTEGER NOT NULL, `batchMsgReceiverIntervalLeft` INTEGER NOT NULL, `batchMsgReceiverIntervalRight` INTEGER NOT NULL, `assFriendCountDay` INTEGER NOT NULL, `assFriendCountHour` INTEGER NOT NULL, `assFriendIntervalLeft` INTEGER NOT NULL, `assFriendIntervalRight` INTEGER NOT NULL, `friendCircleLikeMaxDay` INTEGER NOT NULL, PRIMARY KEY(`key`))");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `daily_execution_frequency_table` (`wechatId` TEXT NOT NULL, `type` TEXT NOT NULL, `dayCount` INTEGER NOT NULL, `hourCount` INTEGER NOT NULL, `batchCount` INTEGER NOT NULL, `searchHourCount` INTEGER NOT NULL DEFAULT 0, `searchBatchCount` INTEGER NOT NULL DEFAULT 0, `lastHourTime` INTEGER, `lastDayTime` INTEGER, `lastBatchTime` INTEGER, `updateTime` INTEGER, PRIMARY KEY(`wechatId`, `type`))");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `rpa_function_table` (`id` INTEGER NOT NULL, `value` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `message_reply_table` (`id` TEXT NOT NULL, `userId` TEXT NOT NULL, `status` INTEGER NOT NULL, `createTime` INTEGER NOT NULL, `updateTime` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_message_reply_table_status` ON `message_reply_table` (`status`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_message_reply_table_userId` ON `message_reply_table` (`userId`)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `wechat_video_comment_message_reply_table` (`id` TEXT NOT NULL, `userId` TEXT NOT NULL, `status` INTEGER NOT NULL, `createTime` INTEGER NOT NULL, `updateTime` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_wechat_video_comment_message_reply_table_status` ON `wechat_video_comment_message_reply_table` (`status`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_wechat_video_comment_message_reply_table_userId` ON `wechat_video_comment_message_reply_table` (`userId`)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `wechat_video_comment_aggregate_chat_table` (`chatId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `id` TEXT NOT NULL, `taskKey` TEXT NOT NULL DEFAULT \'\', `msgId` TEXT NOT NULL DEFAULT \'\', `index` INTEGER NOT NULL, `isSend` INTEGER NOT NULL, `sendStatus` INTEGER NOT NULL, `updateTime` INTEGER, `videoName` TEXT NOT NULL, `thirdUserId` TEXT NOT NULL, `thirdUserNickName` TEXT NOT NULL, `thirdFriendId` TEXT NOT NULL, `thirdFriendNickName` TEXT NOT NULL, `comment` TEXT NOT NULL, `privateReply` TEXT, `commentReply` TEXT, `isLike` INTEGER NOT NULL, `isFollow` INTEGER NOT NULL, `failuresNumber` INTEGER NOT NULL, `likeFrequency` INTEGER NOT NULL, `replyFrequency` INTEGER NOT NULL, `followFrequency` INTEGER NOT NULL)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_wechat_video_comment_aggregate_chat_table_userId` ON `wechat_video_comment_aggregate_chat_table` (`userId`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_wechat_video_comment_aggregate_chat_table_id` ON `wechat_video_comment_aggregate_chat_table` (`id`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_wechat_video_comment_aggregate_chat_table_isSend` ON `wechat_video_comment_aggregate_chat_table` (`isSend`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_wechat_video_comment_aggregate_chat_table_failuresNumber` ON `wechat_video_comment_aggregate_chat_table` (`failuresNumber`)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `wechat_room_msg_all` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `msgId` TEXT NOT NULL, `roomId` TEXT NOT NULL, `roomName` TEXT NOT NULL, `sendId` TEXT NOT NULL, `sendName` TEXT NOT NULL, `content` TEXT NOT NULL, `contentReply` TEXT NOT NULL, `isSend` INTEGER NOT NULL, `time` INTEGER NOT NULL)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `ai_analysis_history_chats_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `type` TEXT NOT NULL, `thirdUserId` TEXT NOT NULL, `thirdUserNickName` TEXT NOT NULL, `thirdFriendId` TEXT NOT NULL, `thirdFriendNickName` TEXT NOT NULL, `msgType` TEXT NOT NULL, `content` TEXT NOT NULL, `time` INTEGER NOT NULL, `role` TEXT NOT NULL, `uploadStatus` INTEGER NOT NULL)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `idx_user_type_time` ON `ai_analysis_history_chats_table` (`userId`, `type`, `time`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `idx_user_friend_time` ON `ai_analysis_history_chats_table` (`userId`, `thirdFriendId`, `time`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `idx_user_id` ON `ai_analysis_history_chats_table` (`userId`)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `tiktok_video_comment_message_reply_table` (`id` TEXT NOT NULL, `userId` TEXT NOT NULL, `status` INTEGER NOT NULL, `createTime` INTEGER NOT NULL, `updateTime` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_tiktok_video_comment_message_reply_table_status` ON `tiktok_video_comment_message_reply_table` (`status`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_tiktok_video_comment_message_reply_table_userId` ON `tiktok_video_comment_message_reply_table` (`userId`)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `tiktok_video_comment_aggregate_chat_table` (`chatId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `id` TEXT NOT NULL, `taskKey` TEXT NOT NULL DEFAULT \'\', `msgId` TEXT NOT NULL DEFAULT \'\', `index` INTEGER NOT NULL, `isSend` INTEGER NOT NULL, `sendStatus` INTEGER NOT NULL, `updateTime` INTEGER, `videoName` TEXT NOT NULL, `thirdUserId` TEXT NOT NULL, `thirdUserNickName` TEXT NOT NULL, `thirdFriendId` TEXT NOT NULL, `thirdFriendNickName` TEXT NOT NULL, `comment` TEXT NOT NULL, `privateReply` TEXT, `commentReply` TEXT, `isLike` INTEGER NOT NULL, `isFollow` INTEGER NOT NULL, `oneClickLeadStatus` INTEGER NOT NULL, `businessToolStatus` INTEGER NOT NULL, `businessToolName` TEXT NOT NULL, `failuresNumber` INTEGER NOT NULL, `likeFrequency` INTEGER NOT NULL, `replyFrequency` INTEGER NOT NULL, `followFrequency` INTEGER NOT NULL)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_tiktok_video_comment_aggregate_chat_table_userId` ON `tiktok_video_comment_aggregate_chat_table` (`userId`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_tiktok_video_comment_aggregate_chat_table_id` ON `tiktok_video_comment_aggregate_chat_table` (`id`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_tiktok_video_comment_aggregate_chat_table_isSend` ON `tiktok_video_comment_aggregate_chat_table` (`isSend`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_tiktok_video_comment_aggregate_chat_table_failuresNumber` ON `tiktok_video_comment_aggregate_chat_table` (`failuresNumber`)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `xhs_video_comment_aggregate_chat_table` (`chatId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `id` TEXT NOT NULL, `taskKey` TEXT NOT NULL DEFAULT \'\', `msgId` TEXT NOT NULL DEFAULT \'\', `index` INTEGER NOT NULL, `isSend` INTEGER NOT NULL, `sendStatus` INTEGER NOT NULL, `updateTime` INTEGER, `videoName` TEXT NOT NULL, `thirdUserId` TEXT NOT NULL, `thirdUserNickName` TEXT NOT NULL, `thirdFriendId` TEXT NOT NULL, `thirdFriendNickName` TEXT NOT NULL, `comment` TEXT NOT NULL, `privateReply` TEXT, `commentReply` TEXT, `isLike` INTEGER NOT NULL, `isFollow` INTEGER NOT NULL, `oneClickLeadStatus` INTEGER NOT NULL, `businessToolStatus` INTEGER NOT NULL, `businessToolName` TEXT NOT NULL, `failuresNumber` INTEGER NOT NULL, `likeFrequency` INTEGER NOT NULL, `replyFrequency` INTEGER NOT NULL, `followFrequency` INTEGER NOT NULL, `platform` TEXT NOT NULL, `replyCommentPmEnabled` INTEGER NOT NULL DEFAULT 0, `replyCommentPmType` INTEGER NOT NULL DEFAULT 0, `replyCommentPmContent` TEXT NOT NULL DEFAULT \'\')");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_xhs_video_comment_aggregate_chat_table_userId` ON `xhs_video_comment_aggregate_chat_table` (`userId`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_xhs_video_comment_aggregate_chat_table_id` ON `xhs_video_comment_aggregate_chat_table` (`id`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_xhs_video_comment_aggregate_chat_table_isSend` ON `xhs_video_comment_aggregate_chat_table` (`isSend`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_xhs_video_comment_aggregate_chat_table_failuresNumber` ON `xhs_video_comment_aggregate_chat_table` (`failuresNumber`)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `xhs_video_comment_message_reply_table` (`id` TEXT NOT NULL, `userId` TEXT NOT NULL, `status` INTEGER NOT NULL, `createTime` INTEGER NOT NULL, `updateTime` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_xhs_video_comment_message_reply_table_status` ON `xhs_video_comment_message_reply_table` (`status`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_xhs_video_comment_message_reply_table_userId` ON `xhs_video_comment_message_reply_table` (`userId`)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `notification_message_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `senderName` TEXT NOT NULL, `messageContent` TEXT NOT NULL, `notificationUserId` INTEGER NOT NULL, `wechatInstanceNumber` INTEGER NOT NULL, `compositeKey` TEXT, `packageName` TEXT, `originalNotificationKey` TEXT, `messageType` INTEGER NOT NULL, `exceptionType` INTEGER NOT NULL, `groupName` TEXT, `receiveTime` INTEGER NOT NULL, `notificationPostTime` INTEGER NOT NULL, `isCloneApp` INTEGER NOT NULL, `userHandle` TEXT, `notificationId` INTEGER NOT NULL, `remark` TEXT, `createTime` INTEGER NOT NULL, `updateTime` INTEGER NOT NULL, `failCount` INTEGER NOT NULL, `saveState` INTEGER NOT NULL)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_notification_message_table_compositeKey` ON `notification_message_table` (`compositeKey`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_notification_message_table_notificationUserId` ON `notification_message_table` (`notificationUserId`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_notification_message_table_wechatInstanceNumber` ON `notification_message_table` (`wechatInstanceNumber`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_notification_message_table_senderName` ON `notification_message_table` (`senderName`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_notification_message_table_messageType` ON `notification_message_table` (`messageType`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_notification_message_table_exceptionType` ON `notification_message_table` (`exceptionType`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_notification_message_table_isCloneApp` ON `notification_message_table` (`isCloneApp`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_notification_message_table_receiveTime` ON `notification_message_table` (`receiveTime`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_notification_message_table_failCount` ON `notification_message_table` (`failCount`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_notification_message_table_saveState` ON `notification_message_table` (`saveState`)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `notification_message_pending_reply_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `senderName` TEXT NOT NULL, `isCloneApp` INTEGER NOT NULL, `isMatchKeyword` INTEGER NOT NULL, `fuzzyKeywords` TEXT NOT NULL, `exactKeywords` TEXT NOT NULL, `createTime` INTEGER NOT NULL, `updateTime` INTEGER NOT NULL, `msgCount` INTEGER NOT NULL, `replyId` TEXT NOT NULL DEFAULT \'\', `defReplyId` TEXT NOT NULL DEFAULT \'\')");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_notification_message_pending_reply_table_userId_senderName_isCloneApp_createTime` ON `notification_message_pending_reply_table` (`userId`, `senderName`, `isCloneApp`, `createTime`)");
        p2.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_notification_message_pending_reply_table_userId_senderName_isCloneApp` ON `notification_message_pending_reply_table` (`userId`, `senderName`, `isCloneApp`)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `crash_log_upload_tab` (`dayKey` TEXT NOT NULL, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, `crashCount` INTEGER NOT NULL, `scriptErrorCount` INTEGER NOT NULL, `errorCount` INTEGER NOT NULL, `uploadStatus` INTEGER NOT NULL, `uploadTrigger` INTEGER NOT NULL, `uploadTryCount` INTEGER NOT NULL, `lastUploadTime` INTEGER, `appVersionCode` INTEGER, `appVersionName` TEXT, `deviceModel` TEXT, PRIMARY KEY(`dayKey`))");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_crash_log_upload_tab_uploadStatus` ON `crash_log_upload_tab` (`uploadStatus`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_crash_log_upload_tab_updatedAt` ON `crash_log_upload_tab` (`updatedAt`)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `function_click_statistics_table` (`recordDate` TEXT NOT NULL, `clickType` INTEGER NOT NULL, `userId` TEXT NOT NULL, `functionKey` TEXT NOT NULL, `clickCount` INTEGER NOT NULL, `taskOnSuccess` INTEGER NOT NULL, `taskOnError` INTEGER NOT NULL, `taskOnCancel` INTEGER NOT NULL, `createTime` INTEGER NOT NULL, `updateTime` INTEGER NOT NULL, PRIMARY KEY(`clickType`, `functionKey`, `recordDate`, `userId`))");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `task_windows_table` (`userId` TEXT NOT NULL, `taskKey` TEXT NOT NULL, `taskEntityJson` TEXT, `createTime` INTEGER NOT NULL, `taskTypeQ` TEXT NOT NULL DEFAULT \'1\', PRIMARY KEY(`taskKey`, `userId`))");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `tiktok_reply_comment_history_table` (`key` TEXT NOT NULL, `userId` TEXT NOT NULL, `authorName` TEXT NOT NULL, `videoDesc` TEXT NOT NULL, `commentNick` TEXT NOT NULL, `commentContent` TEXT NOT NULL, `replyContent` TEXT NOT NULL, `createTime` INTEGER NOT NULL, PRIMARY KEY(`key`))");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_tiktok_reply_comment_history_table_userId` ON `tiktok_reply_comment_history_table` (`userId`)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `new_phrasery_material_table` (`id` TEXT NOT NULL, `userId` TEXT NOT NULL, `title` TEXT NOT NULL, `groupId` INTEGER, `groupName` TEXT, `phraseryType` INTEGER, `supportMoments` INTEGER, `materialTimeEnabled` INTEGER NOT NULL, `materialStartTime` TEXT, `materialEndTime` TEXT, `payload` TEXT NOT NULL, `updateTime` TEXT, PRIMARY KEY(`id`))");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_new_phrasery_material_table_userId` ON `new_phrasery_material_table` (`userId`)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `new_phrasery_match_text_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `materialId` TEXT NOT NULL, `fieldType` INTEGER NOT NULL, `text` TEXT NOT NULL, FOREIGN KEY(`materialId`) REFERENCES `new_phrasery_material_table`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_new_phrasery_match_text_table_userId` ON `new_phrasery_match_text_table` (`userId`)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_new_phrasery_match_text_table_materialId` ON `new_phrasery_match_text_table` (`materialId`)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS `new_phrasery_hit_log_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` TEXT NOT NULL, `materialId` TEXT NOT NULL, `fieldType` INTEGER NOT NULL, `matchedText` TEXT NOT NULL, `messageDigest` TEXT NOT NULL, `hitTime` INTEGER NOT NULL)");
        p2.execSQL("CREATE INDEX IF NOT EXISTS `index_new_phrasery_hit_log_table_userId` ON `new_phrasery_hit_log_table` (`userId`)");
        p2.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        p2.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'5e3995374a429e495fdc80fd23e12037\')");
        return;
    }

    public void dropAllTables(androidx.sqlite.db.SupportSQLiteDatabase p4)
    {
        p4.execSQL("DROP TABLE IF EXISTS `task_add_friend_table`");
        p4.execSQL("DROP TABLE IF EXISTS `wechat_friend_information_table`");
        p4.execSQL("DROP TABLE IF EXISTS `wechat_friend_label_table`");
        p4.execSQL("DROP TABLE IF EXISTS `address_book_friend_table`");
        p4.execSQL("DROP TABLE IF EXISTS `Wechat_friend_operation_record_table`");
        p4.execSQL("DROP TABLE IF EXISTS `task_tiktok_add_friends_table`");
        p4.execSQL("DROP TABLE IF EXISTS `task_result_table`");
        p4.execSQL("DROP TABLE IF EXISTS `task_timeout_retry_table`");
        p4.execSQL("DROP TABLE IF EXISTS `input_add_person_tab`");
        p4.execSQL("DROP TABLE IF EXISTS `phone_address_book_table`");
        p4.execSQL("DROP TABLE IF EXISTS `chat_gpt_table`");
        p4.execSQL("DROP TABLE IF EXISTS `wxz_config_table`");
        p4.execSQL("DROP TABLE IF EXISTS `auto_reply_group_table`");
        p4.execSQL("DROP TABLE IF EXISTS `auto_reply_keywords_table`");
        p4.execSQL("DROP TABLE IF EXISTS `auto_reply_message_table`");
        p4.execSQL("DROP TABLE IF EXISTS `auto_send_friends_table`");
        p4.execSQL("DROP TABLE IF EXISTS `task_queue_table`");
        p4.execSQL("DROP TABLE IF EXISTS `auto_reply_keys_table`");
        p4.execSQL("DROP TABLE IF EXISTS `ai_sns_interaction_model`");
        p4.execSQL("DROP TABLE IF EXISTS `msg_keyword_model`");
        p4.execSQL("DROP TABLE IF EXISTS `script_library_group`");
        p4.execSQL("DROP TABLE IF EXISTS `script_library_keys`");
        p4.execSQL("DROP TABLE IF EXISTS `script_library_content`");
        p4.execSQL("DROP TABLE IF EXISTS `toker_tiktok_avatar_table`");
        p4.execSQL("DROP TABLE IF EXISTS `toker_tiktok_locality_look_history_table`");
        p4.execSQL("DROP TABLE IF EXISTS `toker_tiktok_send_private_history_table`");
        p4.execSQL("DROP TABLE IF EXISTS `toker_tiktok_label_history_table`");
        p4.execSQL("DROP TABLE IF EXISTS `xiao_hong_shu_avatar_table`");
        p4.execSQL("DROP TABLE IF EXISTS `pending_tasks_table`");
        p4.execSQL("DROP TABLE IF EXISTS `app_instance_model`");
        p4.execSQL("DROP TABLE IF EXISTS `open_more_hosting_setting_model`");
        p4.execSQL("DROP TABLE IF EXISTS `aggregate_chat_table`");
        p4.execSQL("DROP TABLE IF EXISTS `gpt_chat_history_table`");
        p4.execSQL("DROP TABLE IF EXISTS `functional_frequency_table`");
        p4.execSQL("DROP TABLE IF EXISTS `daily_execution_frequency_table`");
        p4.execSQL("DROP TABLE IF EXISTS `rpa_function_table`");
        p4.execSQL("DROP TABLE IF EXISTS `message_reply_table`");
        p4.execSQL("DROP TABLE IF EXISTS `wechat_video_comment_message_reply_table`");
        p4.execSQL("DROP TABLE IF EXISTS `wechat_video_comment_aggregate_chat_table`");
        p4.execSQL("DROP TABLE IF EXISTS `wechat_room_msg_all`");
        p4.execSQL("DROP TABLE IF EXISTS `ai_analysis_history_chats_table`");
        p4.execSQL("DROP TABLE IF EXISTS `tiktok_video_comment_message_reply_table`");
        p4.execSQL("DROP TABLE IF EXISTS `tiktok_video_comment_aggregate_chat_table`");
        p4.execSQL("DROP TABLE IF EXISTS `xhs_video_comment_aggregate_chat_table`");
        p4.execSQL("DROP TABLE IF EXISTS `xhs_video_comment_message_reply_table`");
        p4.execSQL("DROP TABLE IF EXISTS `notification_message_table`");
        p4.execSQL("DROP TABLE IF EXISTS `notification_message_pending_reply_table`");
        p4.execSQL("DROP TABLE IF EXISTS `crash_log_upload_tab`");
        p4.execSQL("DROP TABLE IF EXISTS `function_click_statistics_table`");
        p4.execSQL("DROP TABLE IF EXISTS `task_windows_table`");
        p4.execSQL("DROP TABLE IF EXISTS `tiktok_reply_comment_history_table`");
        p4.execSQL("DROP TABLE IF EXISTS `new_phrasery_material_table`");
        p4.execSQL("DROP TABLE IF EXISTS `new_phrasery_match_text_table`");
        p4.execSQL("DROP TABLE IF EXISTS `new_phrasery_hit_log_table`");
        if (com.yunke.repository.db.AppDB_Impl.access$000(this.this$0) != null) {
            int v0_10 = com.yunke.repository.db.AppDB_Impl.access$100(this.this$0).size();
            int v1 = 0;
            while (v1 < v0_10) {
                ((androidx.room.RoomDatabase$Callback) com.yunke.repository.db.AppDB_Impl.access$200(this.this$0).get(v1)).onDestructiveMigration(p4);
                v1++;
            }
        }
        return;
    }

    protected void onCreate(androidx.sqlite.db.SupportSQLiteDatabase p4)
    {
        if (com.yunke.repository.db.AppDB_Impl.access$300(this.this$0) != null) {
            int v0_4 = com.yunke.repository.db.AppDB_Impl.access$400(this.this$0).size();
            int v1 = 0;
            while (v1 < v0_4) {
                ((androidx.room.RoomDatabase$Callback) com.yunke.repository.db.AppDB_Impl.access$500(this.this$0).get(v1)).onCreate(p4);
                v1++;
            }
        }
        return;
    }

    public void onOpen(androidx.sqlite.db.SupportSQLiteDatabase p4)
    {
        com.yunke.repository.db.AppDB_Impl.access$602(this.this$0, p4);
        p4.execSQL("PRAGMA foreign_keys = ON");
        com.yunke.repository.db.AppDB_Impl.access$700(this.this$0, p4);
        if (com.yunke.repository.db.AppDB_Impl.access$800(this.this$0) != null) {
            int v0_3 = com.yunke.repository.db.AppDB_Impl.access$900(this.this$0).size();
            int v1 = 0;
            while (v1 < v0_3) {
                ((androidx.room.RoomDatabase$Callback) com.yunke.repository.db.AppDB_Impl.access$1000(this.this$0).get(v1)).onOpen(p4);
                v1++;
            }
        }
        return;
    }

    public void onPostMigrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        return;
    }

    public void onPreMigrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        androidx.room.util.DBUtil.dropFtsSyncTriggers(p1);
        return;
    }

    protected androidx.room.RoomOpenHelper$ValidationResult onValidateSchema(androidx.sqlite.db.SupportSQLiteDatabase p38)
    {
        int v1_93 = new java.util.HashMap(14);
        v1_93.put("addFriendId", new androidx.room.util.TableInfo$Column("addFriendId", "INTEGER", 1, 1, 0, 1));
        v1_93.put("taskKey", new androidx.room.util.TableInfo$Column("taskKey", "TEXT", 0, 0, 0, 1));
        v1_93.put("friendKey", new androidx.room.util.TableInfo$Column("friendKey", "TEXT", 0, 0, 0, 1));
        v1_93.put("securityFriendKey", new androidx.room.util.TableInfo$Column("securityFriendKey", "TEXT", 0, 0, 0, 1));
        v1_93.put("friendCompany", new androidx.room.util.TableInfo$Column("friendCompany", "TEXT", 0, 0, 0, 1));
        v1_93.put("friendPhone", new androidx.room.util.TableInfo$Column("friendPhone", "TEXT", 0, 0, 0, 1));
        v1_93.put("message", new androidx.room.util.TableInfo$Column("message", "TEXT", 0, 0, 0, 1));
        v1_93.put("remark", new androidx.room.util.TableInfo$Column("remark", "TEXT", 0, 0, 0, 1));
        v1_93.put("label", new androidx.room.util.TableInfo$Column("label", "TEXT", 0, 0, 0, 1));
        v1_93.put("detail", new androidx.room.util.TableInfo$Column("detail", "TEXT", 0, 0, 0, 1));
        v1_93.put("status", new androidx.room.util.TableInfo$Column("status", "TEXT", 0, 0, 0, 1));
        v1_93.put("push_status", new androidx.room.util.TableInfo$Column("push_status", "INTEGER", 1, 0, 0, 1));
        v1_93.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 1, 0, 0, 1));
        v1_93.put("executeTime", new androidx.room.util.TableInfo$Column("executeTime", "INTEGER", 1, 0, 0, 1));
        java.util.List v6_24 = 0;
        String v8_5 = new androidx.room.util.TableInfo("task_add_friend_table", v1_93, new java.util.HashSet(v6_24), new java.util.HashSet(v6_24));
        int v1_30 = androidx.room.util.TableInfo.read(p38, "task_add_friend_table");
        if (v8_5.equals(v1_30)) {
            int v1_36 = new java.util.HashMap(30);
            v1_36.put("id", new androidx.room.util.TableInfo$Column("id", "TEXT", 0, 0, 0, 1));
            v1_36.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 1, 0, 1));
            v1_36.put("userWxId", new androidx.room.util.TableInfo$Column("userWxId", "TEXT", 1, 2, 0, 1));
            v1_36.put("friendWxId", new androidx.room.util.TableInfo$Column("friendWxId", "TEXT", 1, 3, 0, 1));
            v1_36.put("friendPhone", new androidx.room.util.TableInfo$Column("friendPhone", "TEXT", 0, 0, 0, 1));
            v1_36.put("friendHeaderUrl", new androidx.room.util.TableInfo$Column("friendHeaderUrl", "TEXT", 0, 0, 0, 1));
            v1_36.put("avatarLocalPath", new androidx.room.util.TableInfo$Column("avatarLocalPath", "TEXT", 0, 0, 0, 1));
            v1_36.put("avatarUpdateTime", new androidx.room.util.TableInfo$Column("avatarUpdateTime", "INTEGER", 0, 0, 0, 1));
            v1_36.put("avatarSyncTime", new androidx.room.util.TableInfo$Column("avatarSyncTime", "INTEGER", 0, 0, 0, 1));
            v1_36.put("friendNickName", new androidx.room.util.TableInfo$Column("friendNickName", "TEXT", 0, 0, 0, 1));
            v1_36.put("friendRemark", new androidx.room.util.TableInfo$Column("friendRemark", "TEXT", 0, 0, 0, 1));
            v1_36.put("friendPhoneRemark", new androidx.room.util.TableInfo$Column("friendPhoneRemark", "TEXT", 0, 0, 0, 1));
            v1_36.put("friendSex", new androidx.room.util.TableInfo$Column("friendSex", "INTEGER", 0, 0, 0, 1));
            v1_36.put("friendArea", new androidx.room.util.TableInfo$Column("friendArea", "TEXT", 0, 0, 0, 1));
            v1_36.put("friendDesc", new androidx.room.util.TableInfo$Column("friendDesc", "TEXT", 0, 0, 0, 1));
            v1_36.put("source", new androidx.room.util.TableInfo$Column("source", "INTEGER", 0, 0, 0, 1));
            v1_36.put("channel", new androidx.room.util.TableInfo$Column("channel", "INTEGER", 0, 0, 0, 1));
            v1_36.put("remark", new androidx.room.util.TableInfo$Column("remark", "TEXT", 0, 0, 0, 1));
            v1_36.put("labelNames", new androidx.room.util.TableInfo$Column("labelNames", "TEXT", 0, 0, 0, 1));
            v1_36.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 0, 0, 0, 1));
            v1_36.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 0, 0, 0, 1));
            v1_36.put("syncTime", new androidx.room.util.TableInfo$Column("syncTime", "INTEGER", 0, 0, 0, 1));
            v1_36.put("localCommunicationTime", new androidx.room.util.TableInfo$Column("localCommunicationTime", "INTEGER", 0, 0, 0, 1));
            v1_36.put("companyWechat", new androidx.room.util.TableInfo$Column("companyWechat", "INTEGER", 0, 0, 0, 1));
            v1_36.put("communicationStatus", new androidx.room.util.TableInfo$Column("communicationStatus", "INTEGER", 0, 0, 0, 1));
            v1_36.put("salesProgressStr", new androidx.room.util.TableInfo$Column("salesProgressStr", "TEXT", 0, 0, 0, 1));
            v1_36.put("contactResultsStr", new androidx.room.util.TableInfo$Column("contactResultsStr", "TEXT", 0, 0, 0, 1));
            v1_36.put("personalWechat", new androidx.room.util.TableInfo$Column("personalWechat", "TEXT", 0, 0, 0, 1));
            v1_36.put("top", new androidx.room.util.TableInfo$Column("top", "INTEGER", 1, 0, 0, 1));
            v1_36.put("star", new androidx.room.util.TableInfo$Column("star", "INTEGER", 0, 0, 0, 1));
            java.util.List v9_149 = new java.util.HashSet(0);
            String v11_141 = new java.util.HashSet(1);
            v11_141.add(new androidx.room.util.TableInfo$Index("index_wechat_friend_information_table_friendWxId", 0, java.util.Arrays.asList(new String[] {"friendWxId"})), java.util.Arrays.asList(new String[] {"ASC"}))));
            int v12_141 = new androidx.room.util.TableInfo("wechat_friend_information_table", v1_36, v9_149, v11_141);
            int v1_143 = androidx.room.util.TableInfo.read(p38, "wechat_friend_information_table");
            if (v12_141.equals(v1_143)) {
                int v1_145 = new java.util.HashMap(8);
                v1_145.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 1, 0, 1));
                v1_145.put("userWxId", new androidx.room.util.TableInfo$Column("userWxId", "TEXT", 1, 2, 0, 1));
                v1_145.put("friendWxId", new androidx.room.util.TableInfo$Column("friendWxId", "TEXT", 1, 3, 0, 1));
                v1_145.put("labelName", new androidx.room.util.TableInfo$Column("labelName", "TEXT", 1, 4, 0, 1));
                v1_145.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 0, 0, 0, 1));
                v1_145.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 0, 0, 0, 1));
                v1_145.put("startLabel", new androidx.room.util.TableInfo$Column("startLabel", "INTEGER", 0, 0, 0, 1));
                v1_145.put("backgroundColor", new androidx.room.util.TableInfo$Column("backgroundColor", "TEXT", 0, 0, 0, 1));
                int v12_182 = new androidx.room.util.TableInfo("wechat_friend_label_table", v1_145, new java.util.HashSet(0), new java.util.HashSet(0));
                int v1_163 = androidx.room.util.TableInfo.read(p38, "wechat_friend_label_table");
                if (v12_182.equals(v1_163)) {
                    int v1_169 = new java.util.HashMap(7);
                    v1_169.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                    v1_169.put("friendNickName", new androidx.room.util.TableInfo$Column("friendNickName", "TEXT", 0, 0, 0, 1));
                    v1_169.put("friendArea", new androidx.room.util.TableInfo$Column("friendArea", "TEXT", 0, 0, 0, 1));
                    v1_169.put("friendRemark", new androidx.room.util.TableInfo$Column("friendRemark", "TEXT", 0, 0, 0, 1));
                    v1_169.put("friendSex", new androidx.room.util.TableInfo$Column("friendSex", "INTEGER", 1, 0, 0, 1));
                    v1_169.put("friendPhoneRemark", new androidx.room.util.TableInfo$Column("friendPhoneRemark", "TEXT", 0, 0, 0, 1));
                    v1_169.put("avatarLocalPath", new androidx.room.util.TableInfo$Column("avatarLocalPath", "TEXT", 0, 0, 0, 1));
                    StringBuilder v13_84 = new androidx.room.util.TableInfo("address_book_friend_table", v1_169, new java.util.HashSet(v6_24), new java.util.HashSet(v6_24));
                    int v1_204 = androidx.room.util.TableInfo.read(p38, "address_book_friend_table");
                    if (v13_84.equals(v1_204)) {
                        int v1_211 = new java.util.HashMap(11);
                        v1_211.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 0, 1, 0, 1));
                        v1_211.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 0, 0, 1));
                        v1_211.put("userWxId", new androidx.room.util.TableInfo$Column("userWxId", "TEXT", 1, 0, 0, 1));
                        v1_211.put("friendWxId", new androidx.room.util.TableInfo$Column("friendWxId", "TEXT", 1, 0, 0, 1));
                        v1_211.put("type", new androidx.room.util.TableInfo$Column("type", "INTEGER", 0, 0, 0, 1));
                        v1_211.put("salesProgressId", new androidx.room.util.TableInfo$Column("salesProgressId", "TEXT", 0, 0, 0, 1));
                        v1_211.put("contactResultsId", new androidx.room.util.TableInfo$Column("contactResultsId", "TEXT", 0, 0, 0, 1));
                        v1_211.put("remark", new androidx.room.util.TableInfo$Column("remark", "TEXT", 0, 0, 0, 1));
                        v1_211.put("communicationTime", new androidx.room.util.TableInfo$Column("communicationTime", "INTEGER", 0, 0, 0, 1));
                        v1_211.put("companyWechat", new androidx.room.util.TableInfo$Column("companyWechat", "INTEGER", 0, 0, 0, 1));
                        v1_211.put("syncTime", new androidx.room.util.TableInfo$Column("syncTime", "INTEGER", 0, 0, 0, 1));
                        String v11_231 = new java.util.HashSet(0);
                        StringBuilder v13_93 = new java.util.HashSet(1);
                        v13_93.add(new androidx.room.util.TableInfo$Index("index_Wechat_friend_operation_record_table_friendWxId", 0, java.util.Arrays.asList(new String[] {"friendWxId"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                        java.util.List v9_177 = new androidx.room.util.TableInfo("Wechat_friend_operation_record_table", v1_211, v11_231, v13_93);
                        int v1_253 = androidx.room.util.TableInfo.read(p38, "Wechat_friend_operation_record_table");
                        if (v9_177.equals(v1_253)) {
                            int v1_255 = new java.util.HashMap(9);
                            v1_255.put("tikTokId", new androidx.room.util.TableInfo$Column("tikTokId", "TEXT", 1, 0, 0, 1));
                            v1_255.put("tikTokName", new androidx.room.util.TableInfo$Column("tikTokName", "TEXT", 1, 0, 0, 1));
                            v1_255.put("customerTikTokId", new androidx.room.util.TableInfo$Column("customerTikTokId", "TEXT", 1, 0, 0, 1));
                            v1_255.put("customerTikTokName", new androidx.room.util.TableInfo$Column("customerTikTokName", "TEXT", 1, 0, 0, 1));
                            v1_255.put("customerPhone", new androidx.room.util.TableInfo$Column("customerPhone", "TEXT", 1, 1, 0, 1));
                            v1_255.put("customerRemark", new androidx.room.util.TableInfo$Column("customerRemark", "TEXT", 1, 0, 0, 1));
                            v1_255.put("jdPinCode", new androidx.room.util.TableInfo$Column("jdPinCode", "TEXT", 1, 0, 0, 1));
                            v1_255.put("jdAccountType", new androidx.room.util.TableInfo$Column("jdAccountType", "TEXT", 1, 0, 0, 1));
                            v1_255.put("status", new androidx.room.util.TableInfo$Column("status", "INTEGER", 1, 0, 0, 1));
                            String v11_235 = new androidx.room.util.TableInfo("task_tiktok_add_friends_table", v1_255, new java.util.HashSet(v6_24), new java.util.HashSet(v6_24));
                            int v1_257 = androidx.room.util.TableInfo.read(p38, "task_tiktok_add_friends_table");
                            if (v11_235.equals(v1_257)) {
                                int v1_259 = new java.util.HashMap(4);
                                v1_259.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                                v1_259.put("result", new androidx.room.util.TableInfo$Column("result", "TEXT", 1, 0, 0, 1));
                                v1_259.put("pushState", new androidx.room.util.TableInfo$Column("pushState", "INTEGER", 1, 0, 0, 1));
                                v1_259.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 1, 0, 0, 1));
                                StringBuilder v13_97 = new androidx.room.util.TableInfo("task_result_table", v1_259, new java.util.HashSet(0), new java.util.HashSet(0));
                                int v1_261 = androidx.room.util.TableInfo.read(p38, "task_result_table");
                                if (v13_97.equals(v1_261)) {
                                    int v1_263 = new java.util.HashMap(7);
                                    v1_263.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 0, 1, 0, 1));
                                    v1_263.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 0, 0, 1));
                                    v1_263.put("taskType", new androidx.room.util.TableInfo$Column("taskType", "TEXT", 0, 0, 0, 1));
                                    v1_263.put("taskCompleteBodyJson", new androidx.room.util.TableInfo$Column("taskCompleteBodyJson", "TEXT", 0, 0, 0, 1));
                                    v1_263.put("retryCount", new androidx.room.util.TableInfo$Column("retryCount", "INTEGER", 0, 0, 0, 1));
                                    v1_263.put("taskKey", new androidx.room.util.TableInfo$Column("taskKey", "TEXT", 0, 0, 0, 1));
                                    v1_263.put("taskFriendKey", new androidx.room.util.TableInfo$Column("taskFriendKey", "TEXT", 0, 0, 0, 1));
                                    StringBuilder v13_99 = new androidx.room.util.TableInfo("task_timeout_retry_table", v1_263, new java.util.HashSet(v6_24), new java.util.HashSet(v6_24));
                                    int v1_265 = androidx.room.util.TableInfo.read(p38, "task_timeout_retry_table");
                                    if (v13_99.equals(v1_265)) {
                                        int v1_267 = new java.util.HashMap(4);
                                        v1_267.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 1, 0, 1));
                                        v1_267.put("friendKey", new androidx.room.util.TableInfo$Column("friendKey", "TEXT", 1, 2, 0, 1));
                                        v1_267.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 0, 0, 0, 1));
                                        v1_267.put("state", new androidx.room.util.TableInfo$Column("state", "INTEGER", 1, 0, 0, 1));
                                        StringBuilder v13_101 = new androidx.room.util.TableInfo("input_add_person_tab", v1_267, new java.util.HashSet(v6_24), new java.util.HashSet(v6_24));
                                        int v1_269 = androidx.room.util.TableInfo.read(p38, "input_add_person_tab");
                                        if (v13_101.equals(v1_269)) {
                                            int v1_271 = new java.util.HashMap(4);
                                            v1_271.put("phone", new androidx.room.util.TableInfo$Column("phone", "TEXT", 1, 1, 0, 1));
                                            v1_271.put("name", new androidx.room.util.TableInfo$Column("name", "TEXT", 0, 0, 0, 1));
                                            v1_271.put("state", new androidx.room.util.TableInfo$Column("state", "INTEGER", 1, 0, 0, 1));
                                            v1_271.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 0, 0, 0, 1));
                                            int v14_1 = new androidx.room.util.TableInfo("phone_address_book_table", v1_271, new java.util.HashSet(0), new java.util.HashSet(0));
                                            int v1_2 = androidx.room.util.TableInfo.read(p38, "phone_address_book_table");
                                            if (v14_1.equals(v1_2)) {
                                                int v1_4 = new java.util.HashMap(6);
                                                v1_4.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 0, 1, 0, 1));
                                                v1_4.put("message", new androidx.room.util.TableInfo$Column("message", "TEXT", 1, 0, 0, 1));
                                                v1_4.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 0, 0, 0, 1));
                                                v1_4.put("type", new androidx.room.util.TableInfo$Column("type", "INTEGER", 1, 0, 0, 1));
                                                v1_4.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 0, 0, 0, 1));
                                                v1_4.put("key", new androidx.room.util.TableInfo$Column("key", "TEXT", 1, 0, 0, 1));
                                                String v15_2 = new androidx.room.util.TableInfo("chat_gpt_table", v1_4, new java.util.HashSet(0), new java.util.HashSet(0));
                                                int v1_6 = androidx.room.util.TableInfo.read(p38, "chat_gpt_table");
                                                if (v15_2.equals(v1_6)) {
                                                    int v1_8 = new java.util.HashMap(1);
                                                    v1_8.put("config", new androidx.room.util.TableInfo$Column("config", "TEXT", 1, 1, 0, 1));
                                                    int v14_5 = new androidx.room.util.TableInfo("wxz_config_table", v1_8, new java.util.HashSet(v6_24), new java.util.HashSet(v6_24));
                                                    int v1_10 = androidx.room.util.TableInfo.read(p38, "wxz_config_table");
                                                    if (v14_5.equals(v1_10)) {
                                                        int v1_12 = new java.util.HashMap(16);
                                                        v1_12.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                                                        v1_12.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 0, 0, 1));
                                                        v1_12.put("groupName", new androidx.room.util.TableInfo$Column("groupName", "TEXT", 1, 0, 0, 1));
                                                        v1_12.put("startTime", new androidx.room.util.TableInfo$Column("startTime", "INTEGER", 1, 0, 0, 1));
                                                        v1_12.put("endTime", new androidx.room.util.TableInfo$Column("endTime", "INTEGER", 1, 0, 0, 1));
                                                        v1_12.put("wechatLabel", new androidx.room.util.TableInfo$Column("wechatLabel", "TEXT", 1, 0, 0, 1));
                                                        v1_12.put("suffix", new androidx.room.util.TableInfo$Column("suffix", "TEXT", 1, 0, 0, 1));
                                                        v1_12.put("count", new androidx.room.util.TableInfo$Column("count", "INTEGER", 1, 0, 0, 1));
                                                        v1_12.put("messageSwitch", new androidx.room.util.TableInfo$Column("messageSwitch", "INTEGER", 0, 0, 0, 1));
                                                        v1_12.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 0, 0, 0, 1));
                                                        v1_12.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 0, 0, 0, 1));
                                                        v1_12.put("sendTime", new androidx.room.util.TableInfo$Column("sendTime", "INTEGER", 0, 0, 0, 1));
                                                        v1_12.put("library", new androidx.room.util.TableInfo$Column("library", "INTEGER", 0, 0, 0, 1));
                                                        v1_12.put("largeLanguageModel", new androidx.room.util.TableInfo$Column("largeLanguageModel", "INTEGER", 0, 0, 0, 1));
                                                        v1_12.put("pid", new androidx.room.util.TableInfo$Column("pid", "TEXT", 0, 0, 0, 1));
                                                        v1_12.put("source", new androidx.room.util.TableInfo$Column("source", "TEXT", 0, 0, 0, 1));
                                                        String v15_5 = new androidx.room.util.TableInfo("auto_reply_group_table", v1_12, new java.util.HashSet(0), new java.util.HashSet(0));
                                                        int v1_14 = androidx.room.util.TableInfo.read(p38, "auto_reply_group_table");
                                                        if (v15_5.equals(v1_14)) {
                                                            int v1_16 = new java.util.HashMap(7);
                                                            v1_16.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                                                            v1_16.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 0, 0, 1));
                                                            v1_16.put("groupId", new androidx.room.util.TableInfo$Column("groupId", "INTEGER", 1, 0, 0, 1));
                                                            v1_16.put("accurateWords", new androidx.room.util.TableInfo$Column("accurateWords", "TEXT", 1, 0, 0, 1));
                                                            v1_16.put("fuzzyWords", new androidx.room.util.TableInfo$Column("fuzzyWords", "TEXT", 1, 0, 0, 1));
                                                            v1_16.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 0, 0, 0, 1));
                                                            v1_16.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 0, 0, 0, 1));
                                                            int v14_18 = new androidx.room.util.TableInfo("auto_reply_keywords_table", v1_16, new java.util.HashSet(0), new java.util.HashSet(0));
                                                            int v1_18 = androidx.room.util.TableInfo.read(p38, "auto_reply_keywords_table");
                                                            if (v14_18.equals(v1_18)) {
                                                                int v1_20 = new java.util.HashMap(6);
                                                                v1_20.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                                                                v1_20.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 0, 0, 1));
                                                                v1_20.put("groupId", new androidx.room.util.TableInfo$Column("groupId", "INTEGER", 1, 0, 0, 1));
                                                                v1_20.put("message", new androidx.room.util.TableInfo$Column("message", "TEXT", 1, 0, 0, 1));
                                                                v1_20.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 0, 0, 0, 1));
                                                                v1_20.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 0, 0, 0, 1));
                                                                int v14_19 = 0;
                                                                int v14_21 = new androidx.room.util.TableInfo("auto_reply_message_table", v1_20, new java.util.HashSet(v14_19), new java.util.HashSet(v14_19));
                                                                int v1_22 = androidx.room.util.TableInfo.read(p38, "auto_reply_message_table");
                                                                if (v14_21.equals(v1_22)) {
                                                                    int v1_24 = new java.util.HashMap(4);
                                                                    v1_24.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                                                                    v1_24.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 0, 0, 1));
                                                                    v1_24.put("friendName", new androidx.room.util.TableInfo$Column("friendName", "TEXT", 1, 0, 0, 1));
                                                                    v1_24.put("sendDate", new androidx.room.util.TableInfo$Column("sendDate", "INTEGER", 0, 0, 0, 1));
                                                                    int v14_24 = new androidx.room.util.TableInfo("auto_send_friends_table", v1_24, new java.util.HashSet(0), new java.util.HashSet(0));
                                                                    int v1_26 = androidx.room.util.TableInfo.read(p38, "auto_send_friends_table");
                                                                    if (v14_24.equals(v1_26)) {
                                                                        int v1_28 = new java.util.HashMap(6);
                                                                        v1_28.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                                                                        v1_28.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 0, 0, 1));
                                                                        v1_28.put("taskKey", new androidx.room.util.TableInfo$Column("taskKey", "TEXT", 1, 0, 0, 1));
                                                                        v1_28.put("taskType", new androidx.room.util.TableInfo$Column("taskType", "TEXT", 1, 0, 0, 1));
                                                                        v1_28.put("taskEntity", new androidx.room.util.TableInfo$Column("taskEntity", "TEXT", 1, 0, 0, 1));
                                                                        v1_28.put("sendPeople", new androidx.room.util.TableInfo$Column("sendPeople", "TEXT", 0, 0, 0, 1));
                                                                        int v14_27 = new androidx.room.util.TableInfo("task_queue_table", v1_28, new java.util.HashSet(0), new java.util.HashSet(0));
                                                                        int v1_32 = androidx.room.util.TableInfo.read(p38, "task_queue_table");
                                                                        if (v14_27.equals(v1_32)) {
                                                                            int v1_34 = new java.util.HashMap(7);
                                                                            v1_34.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                                                                            v1_34.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 0, 0, 1));
                                                                            v1_34.put("groupId", new androidx.room.util.TableInfo$Column("groupId", "INTEGER", 1, 0, 0, 1));
                                                                            v1_34.put("matchModel", new androidx.room.util.TableInfo$Column("matchModel", "INTEGER", 1, 0, 0, 1));
                                                                            v1_34.put("key", new androidx.room.util.TableInfo$Column("key", "TEXT", 1, 0, 0, 1));
                                                                            v1_34.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 0, 0, 0, 1));
                                                                            v1_34.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 0, 0, 0, 1));
                                                                            java.util.List v6_53 = new java.util.HashSet(0);
                                                                            String v11_18 = new java.util.HashSet(1);
                                                                            v11_18.add(new androidx.room.util.TableInfo$Index("index_auto_reply_keys_table_userId_key_matchModel", 0, java.util.Arrays.asList(new String[] {"userId", "key", "matchModel"})), java.util.Arrays.asList(new String[] {"ASC", "ASC", "ASC"}))));
                                                                            java.util.List v9_27 = new androidx.room.util.TableInfo("auto_reply_keys_table", v1_34, v6_53, v11_18);
                                                                            int v1_38 = androidx.room.util.TableInfo.read(p38, "auto_reply_keys_table");
                                                                            if (v9_27.equals(v1_38)) {
                                                                                int v1_40 = new java.util.HashMap(10);
                                                                                v1_40.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                                                                                v1_40.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 0, 0, 1));
                                                                                v1_40.put("md5", new androidx.room.util.TableInfo$Column("md5", "TEXT", 1, 0, 0, 1));
                                                                                v1_40.put("wxNickName", new androidx.room.util.TableInfo$Column("wxNickName", "TEXT", 1, 0, 0, 1));
                                                                                v1_40.put("content", new androidx.room.util.TableInfo$Column("content", "TEXT", 1, 0, 0, 1));
                                                                                v1_40.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 0, 0, 0, 1));
                                                                                v1_40.put("reply", new androidx.room.util.TableInfo$Column("reply", "TEXT", 1, 0, 0, 1));
                                                                                v1_40.put("like", new androidx.room.util.TableInfo$Column("like", "TEXT", 1, 0, 0, 1));
                                                                                v1_40.put("replyTime", new androidx.room.util.TableInfo$Column("replyTime", "INTEGER", 0, 0, 0, 1));
                                                                                v1_40.put("status", new androidx.room.util.TableInfo$Column("status", "TEXT", 1, 0, 0, 1));
                                                                                java.util.List v9_41 = new java.util.HashSet(0);
                                                                                int v10_48 = new java.util.HashSet(1);
                                                                                v10_48.add(new androidx.room.util.TableInfo$Index("index_ai_sns_interaction_model_userId_md5", 0, java.util.Arrays.asList(new String[] {"userId", "md5"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                java.util.List v6_58 = new androidx.room.util.TableInfo("ai_sns_interaction_model", v1_40, v9_41, v10_48);
                                                                                int v1_42 = androidx.room.util.TableInfo.read(p38, "ai_sns_interaction_model");
                                                                                if (v6_58.equals(v1_42)) {
                                                                                    int v1_44 = new java.util.HashMap(12);
                                                                                    v1_44.put("_id", new androidx.room.util.TableInfo$Column("_id", "INTEGER", 1, 1, 0, 1));
                                                                                    v1_44.put("combinationMsg", new androidx.room.util.TableInfo$Column("combinationMsg", "TEXT", 1, 0, 0, 1));
                                                                                    v1_44.put("screenshotTime", new androidx.room.util.TableInfo$Column("screenshotTime", "INTEGER", 0, 0, 0, 1));
                                                                                    v1_44.put("roomid", new androidx.room.util.TableInfo$Column("roomid", "TEXT", 0, 0, 0, 1));
                                                                                    v1_44.put("toNickName", new androidx.room.util.TableInfo$Column("toNickName", "TEXT", 0, 0, 0, 1));
                                                                                    v1_44.put("userWxNickName", new androidx.room.util.TableInfo$Column("userWxNickName", "TEXT", 0, 0, 0, 1));
                                                                                    v1_44.put("customerWxNickName", new androidx.room.util.TableInfo$Column("customerWxNickName", "TEXT", 0, 0, 0, 1));
                                                                                    v1_44.put("message", new androidx.room.util.TableInfo$Column("message", "TEXT", 1, 0, 0, 1));
                                                                                    v1_44.put("type", new androidx.room.util.TableInfo$Column("type", "INTEGER", 1, 0, 0, 1));
                                                                                    v1_44.put("packageName", new androidx.room.util.TableInfo$Column("packageName", "TEXT", 1, 0, 0, 1));
                                                                                    v1_44.put("keyword", new androidx.room.util.TableInfo$Column("keyword", "TEXT", 1, 0, 0, 1));
                                                                                    v1_44.put("scriptLibraryId", new androidx.room.util.TableInfo$Column("scriptLibraryId", "TEXT", 1, 0, 0, 1));
                                                                                    int v10_52 = new androidx.room.util.TableInfo("msg_keyword_model", v1_44, new java.util.HashSet(0), new java.util.HashSet(0));
                                                                                    int v1_46 = androidx.room.util.TableInfo.read(p38, "msg_keyword_model");
                                                                                    if (v10_52.equals(v1_46)) {
                                                                                        int v1_48 = new java.util.HashMap(5);
                                                                                        v1_48.put("id", new androidx.room.util.TableInfo$Column("id", "TEXT", 1, 1, 0, 1));
                                                                                        v1_48.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 0, 0, 1));
                                                                                        v1_48.put("name", new androidx.room.util.TableInfo$Column("name", "TEXT", 1, 0, 0, 1));
                                                                                        v1_48.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 0, 0, 0, 1));
                                                                                        v1_48.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 0, 0, 0, 1));
                                                                                        int v14_39 = new androidx.room.util.TableInfo("script_library_group", v1_48, new java.util.HashSet(0), new java.util.HashSet(0));
                                                                                        int v1_50 = androidx.room.util.TableInfo.read(p38, "script_library_group");
                                                                                        if (v14_39.equals(v1_50)) {
                                                                                            int v1_52 = new java.util.HashMap(6);
                                                                                            v1_52.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                                                                                            v1_52.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 0, 0, 1));
                                                                                            v1_52.put("groupId", new androidx.room.util.TableInfo$Column("groupId", "TEXT", 1, 0, 0, 1));
                                                                                            v1_52.put("key", new androidx.room.util.TableInfo$Column("key", "TEXT", 1, 0, 0, 1));
                                                                                            v1_52.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 0, 0, 0, 1));
                                                                                            v1_52.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 0, 0, 0, 1));
                                                                                            int v14_45 = new java.util.HashSet(1);
                                                                                            v14_45.add(new androidx.room.util.TableInfo$ForeignKey("script_library_group", "CASCADE", "NO ACTION", java.util.Arrays.asList(new String[] {"groupId"})), java.util.Arrays.asList(new String[] {"id"}))));
                                                                                            String v15_25 = new java.util.HashSet(2);
                                                                                            v15_25.add(new androidx.room.util.TableInfo$Index("index_script_library_keys_groupId", 0, java.util.Arrays.asList(new String[] {"groupId"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                            v15_25.add(new androidx.room.util.TableInfo$Index("index_script_library_keys_key", 0, java.util.Arrays.asList(new String[] {"key"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                            int v2_6 = new androidx.room.util.TableInfo("script_library_keys", v1_52, v14_45, v15_25);
                                                                                            int v1_54 = androidx.room.util.TableInfo.read(p38, "script_library_keys");
                                                                                            if (v2_6.equals(v1_54)) {
                                                                                                int v1_56 = new java.util.HashMap(6);
                                                                                                v1_56.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                                                                                                v1_56.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 0, 0, 1));
                                                                                                v1_56.put("groupId", new androidx.room.util.TableInfo$Column("groupId", "TEXT", 1, 0, 0, 1));
                                                                                                v1_56.put("content", new androidx.room.util.TableInfo$Column("content", "TEXT", 1, 0, 0, 1));
                                                                                                v1_56.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 0, 0, 0, 1));
                                                                                                v1_56.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 0, 0, 0, 1));
                                                                                                int v2_15 = new java.util.HashSet(1);
                                                                                                v2_15.add(new androidx.room.util.TableInfo$ForeignKey("script_library_group", "CASCADE", "NO ACTION", java.util.Arrays.asList(new String[] {"groupId"})), java.util.Arrays.asList(new String[] {"id"}))));
                                                                                                String v3_13 = new java.util.HashSet(2);
                                                                                                v3_13.add(new androidx.room.util.TableInfo$Index("index_script_library_content_groupId", 0, java.util.Arrays.asList(new String[] {"groupId"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                v3_13.add(new androidx.room.util.TableInfo$Index("index_script_library_content_content", 0, java.util.Arrays.asList(new String[] {"content"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                java.util.List v6_88 = new androidx.room.util.TableInfo("script_library_content", v1_56, v2_15, v3_13);
                                                                                                int v1_58 = androidx.room.util.TableInfo.read(p38, "script_library_content");
                                                                                                if (v6_88.equals(v1_58)) {
                                                                                                    int v1_60 = new java.util.HashMap(5);
                                                                                                    v1_60.put("tiktokId", new androidx.room.util.TableInfo$Column("tiktokId", "TEXT", 1, 1, 0, 1));
                                                                                                    v1_60.put("imgPath", new androidx.room.util.TableInfo$Column("imgPath", "TEXT", 1, 0, 0, 1));
                                                                                                    v1_60.put("url", new androidx.room.util.TableInfo$Column("url", "TEXT", 1, 0, 0, 1));
                                                                                                    v1_60.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 0, 0, 0, 1));
                                                                                                    v1_60.put("uploadTime", new androidx.room.util.TableInfo$Column("uploadTime", "INTEGER", 0, 0, 0, 1));
                                                                                                    java.util.List v6_90 = new androidx.room.util.TableInfo("toker_tiktok_avatar_table", v1_60, new java.util.HashSet(0), new java.util.HashSet(0));
                                                                                                    int v1_62 = androidx.room.util.TableInfo.read(p38, "toker_tiktok_avatar_table");
                                                                                                    if (v6_90.equals(v1_62)) {
                                                                                                        int v1_64 = new java.util.HashMap(10);
                                                                                                        v1_64.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                                                                                                        v1_64.put("uid", new androidx.room.util.TableInfo$Column("uid", "TEXT", 1, 0, 0, 1));
                                                                                                        v1_64.put("key", new androidx.room.util.TableInfo$Column("key", "TEXT", 1, 0, 0, 1));
                                                                                                        v1_64.put("name", new androidx.room.util.TableInfo$Column("name", "TEXT", 1, 0, 0, 1));
                                                                                                        v1_64.put("comment", new androidx.room.util.TableInfo$Column("comment", "TEXT", 1, 0, 0, 1));
                                                                                                        v1_64.put("time", new androidx.room.util.TableInfo$Column("time", "TEXT", 1, 0, 0, 1));
                                                                                                        v1_64.put("likeNumber", new androidx.room.util.TableInfo$Column("likeNumber", "TEXT", 1, 0, 0, 1));
                                                                                                        v1_64.put("collectNumber", new androidx.room.util.TableInfo$Column("collectNumber", "TEXT", 1, 0, 0, 1));
                                                                                                        v1_64.put("commentNumber", new androidx.room.util.TableInfo$Column("commentNumber", "TEXT", 1, 0, 0, 1));
                                                                                                        v1_64.put("shareNumber", new androidx.room.util.TableInfo$Column("shareNumber", "TEXT", 1, 0, 0, 1));
                                                                                                        java.util.List v6_92 = new androidx.room.util.TableInfo("toker_tiktok_locality_look_history_table", v1_64, new java.util.HashSet(0), new java.util.HashSet(0));
                                                                                                        int v1_66 = androidx.room.util.TableInfo.read(p38, "toker_tiktok_locality_look_history_table");
                                                                                                        if (v6_92.equals(v1_66)) {
                                                                                                            int v1_68 = new java.util.HashMap(4);
                                                                                                            v1_68.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                                                                                                            v1_68.put("uid", new androidx.room.util.TableInfo$Column("uid", "TEXT", 1, 0, 0, 1));
                                                                                                            v1_68.put("key", new androidx.room.util.TableInfo$Column("key", "TEXT", 1, 0, 0, 1));
                                                                                                            v1_68.put("name", new androidx.room.util.TableInfo$Column("name", "TEXT", 1, 0, 0, 1));
                                                                                                            int v14_54 = 0;
                                                                                                            java.util.List v6_95 = new androidx.room.util.TableInfo("toker_tiktok_send_private_history_table", v1_68, new java.util.HashSet(v14_54), new java.util.HashSet(v14_54));
                                                                                                            int v1_70 = androidx.room.util.TableInfo.read(p38, "toker_tiktok_send_private_history_table");
                                                                                                            if (v6_95.equals(v1_70)) {
                                                                                                                int v1_72 = new java.util.HashMap(10);
                                                                                                                v1_72.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                                                                                                                v1_72.put("name", new androidx.room.util.TableInfo$Column("name", "TEXT", 1, 0, 0, 1));
                                                                                                                v1_72.put("isAuth", new androidx.room.util.TableInfo$Column("isAuth", "INTEGER", 1, 0, 0, 1));
                                                                                                                v1_72.put("isDefault", new androidx.room.util.TableInfo$Column("isDefault", "INTEGER", 1, 0, 0, 1));
                                                                                                                v1_72.put("type", new androidx.room.util.TableInfo$Column("type", "INTEGER", 1, 0, 0, 1));
                                                                                                                v1_72.put("isDelete", new androidx.room.util.TableInfo$Column("isDelete", "INTEGER", 1, 0, 0, 1));
                                                                                                                v1_72.put("isSort", new androidx.room.util.TableInfo$Column("isSort", "INTEGER", 1, 0, 0, 1));
                                                                                                                v1_72.put("materialCount", new androidx.room.util.TableInfo$Column("materialCount", "INTEGER", 1, 0, 0, 1));
                                                                                                                v1_72.put("isChoose", new androidx.room.util.TableInfo$Column("isChoose", "INTEGER", 1, 0, 0, 1));
                                                                                                                v1_72.put("chooseType", new androidx.room.util.TableInfo$Column("chooseType", "TEXT", 1, 0, 0, 1));
                                                                                                                int v12_18 = new androidx.room.util.TableInfo("toker_tiktok_label_history_table", v1_72, new java.util.HashSet(0), new java.util.HashSet(0));
                                                                                                                int v1_74 = androidx.room.util.TableInfo.read(p38, "toker_tiktok_label_history_table");
                                                                                                                if (v12_18.equals(v1_74)) {
                                                                                                                    int v1_76 = new java.util.HashMap(5);
                                                                                                                    v1_76.put("tiktokId", new androidx.room.util.TableInfo$Column("tiktokId", "TEXT", 1, 1, 0, 1));
                                                                                                                    v1_76.put("imgPath", new androidx.room.util.TableInfo$Column("imgPath", "TEXT", 1, 0, 0, 1));
                                                                                                                    v1_76.put("url", new androidx.room.util.TableInfo$Column("url", "TEXT", 1, 0, 0, 1));
                                                                                                                    v1_76.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 0, 0, 0, 1));
                                                                                                                    v1_76.put("uploadTime", new androidx.room.util.TableInfo$Column("uploadTime", "INTEGER", 0, 0, 0, 1));
                                                                                                                    int v12_20 = new androidx.room.util.TableInfo("xiao_hong_shu_avatar_table", v1_76, new java.util.HashSet(0), new java.util.HashSet(0));
                                                                                                                    int v1_78 = androidx.room.util.TableInfo.read(p38, "xiao_hong_shu_avatar_table");
                                                                                                                    if (v12_20.equals(v1_78)) {
                                                                                                                        int v1_80 = new java.util.HashMap(15);
                                                                                                                        v1_80.put("taskKey", new androidx.room.util.TableInfo$Column("taskKey", "TEXT", 1, 1, 0, 1));
                                                                                                                        v1_80.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 0, 0, 1));
                                                                                                                        v1_80.put("taskType", new androidx.room.util.TableInfo$Column("taskType", "TEXT", 1, 0, 0, 1));
                                                                                                                        v1_80.put("taskName", new androidx.room.util.TableInfo$Column("taskName", "TEXT", 1, 0, "\'\'", 1));
                                                                                                                        v1_80.put("taskEntity", new androidx.room.util.TableInfo$Column("taskEntity", "TEXT", 1, 0, 0, 1));
                                                                                                                        v1_80.put("sendPeople", new androidx.room.util.TableInfo$Column("sendPeople", "TEXT", 0, 0, 0, 1));
                                                                                                                        v1_80.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 0, 0, 0, 1));
                                                                                                                        v1_80.put("taskStatus", new androidx.room.util.TableInfo$Column("taskStatus", "TEXT", 0, 0, 0, 1));
                                                                                                                        v1_80.put("isCondition", new androidx.room.util.TableInfo$Column("isCondition", "TEXT", 0, 0, 0, 1));
                                                                                                                        v1_80.put("taskTypeQ", new androidx.room.util.TableInfo$Column("taskTypeQ", "TEXT", 0, 0, 0, 1));
                                                                                                                        v1_80.put("failCount", new androidx.room.util.TableInfo$Column("failCount", "INTEGER", 1, 0, 0, 1));
                                                                                                                        v1_80.put("executeCount", new androidx.room.util.TableInfo$Column("executeCount", "INTEGER", 1, 0, "0", 1));
                                                                                                                        v1_80.put("superiorLimitTime", new androidx.room.util.TableInfo$Column("superiorLimitTime", "INTEGER", 0, 0, 0, 1));
                                                                                                                        v1_80.put("isGetComment", new androidx.room.util.TableInfo$Column("isGetComment", "INTEGER", 1, 0, "0", 1));
                                                                                                                        v1_80.put("wechatId", new androidx.room.util.TableInfo$Column("wechatId", "TEXT", 1, 0, "\'\'", 1));
                                                                                                                        int v14_62 = new androidx.room.util.TableInfo("pending_tasks_table", v1_80, new java.util.HashSet(0), new java.util.HashSet(0));
                                                                                                                        int v1_82 = androidx.room.util.TableInfo.read(p38, "pending_tasks_table");
                                                                                                                        if (v14_62.equals(v1_82)) {
                                                                                                                            int v1_84 = new java.util.HashMap(9);
                                                                                                                            v1_84.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                                                                                                                            v1_84.put("categoryName", new androidx.room.util.TableInfo$Column("categoryName", "TEXT", 1, 0, 0, 1));
                                                                                                                            v1_84.put("account", new androidx.room.util.TableInfo$Column("account", "TEXT", 1, 0, 0, 1));
                                                                                                                            v1_84.put("name", new androidx.room.util.TableInfo$Column("name", "TEXT", 1, 0, 0, 1));
                                                                                                                            v1_84.put("avatarUrl", new androidx.room.util.TableInfo$Column("avatarUrl", "TEXT", 1, 0, 0, 1));
                                                                                                                            v1_84.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 1, 0, 0, 1));
                                                                                                                            v1_84.put("errorType", new androidx.room.util.TableInfo$Column("errorType", "INTEGER", 1, 0, 0, 1));
                                                                                                                            v1_84.put("index", new androidx.room.util.TableInfo$Column("index", "INTEGER", 1, 0, 0, 1));
                                                                                                                            v1_84.put("select", new androidx.room.util.TableInfo$Column("select", "INTEGER", 1, 0, 0, 1));
                                                                                                                            java.util.List v6_138 = new java.util.HashSet(0);
                                                                                                                            java.util.List v9_83 = new java.util.HashSet(2);
                                                                                                                            v9_83.add(new androidx.room.util.TableInfo$Index("index_app_instance_model_categoryName", 0, java.util.Arrays.asList(new String[] {"categoryName"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                            v9_83.add(new androidx.room.util.TableInfo$Index("index_app_instance_model_account", 0, java.util.Arrays.asList(new String[] {"account"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                            androidx.room.util.TableInfo v4_8 = new androidx.room.util.TableInfo("app_instance_model", v1_84, v6_138, v9_83);
                                                                                                                            int v1_86 = androidx.room.util.TableInfo.read(p38, "app_instance_model");
                                                                                                                            if (v4_8.equals(v1_86)) {
                                                                                                                                int v1_88 = new java.util.HashMap(17);
                                                                                                                                v1_88.put("key", new androidx.room.util.TableInfo$Column("key", "TEXT", 1, 1, 0, 1));
                                                                                                                                v1_88.put("taskKey", new androidx.room.util.TableInfo$Column("taskKey", "TEXT", 1, 0, 0, 1));
                                                                                                                                v1_88.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 0, 0, 1));
                                                                                                                                v1_88.put("taskType", new androidx.room.util.TableInfo$Column("taskType", "TEXT", 1, 0, 0, 1));
                                                                                                                                v1_88.put("taskEntity", new androidx.room.util.TableInfo$Column("taskEntity", "TEXT", 1, 0, 0, 1));
                                                                                                                                v1_88.put("sendPeople", new androidx.room.util.TableInfo$Column("sendPeople", "TEXT", 0, 0, 0, 1));
                                                                                                                                v1_88.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 0, 0, 0, 1));
                                                                                                                                v1_88.put("eachExecutionInterval", new androidx.room.util.TableInfo$Column("eachExecutionInterval", "INTEGER", 0, 0, 0, 1));
                                                                                                                                v1_88.put("performRestrictionsEachTime", new androidx.room.util.TableInfo$Column("performRestrictionsEachTime", "INTEGER", 1, 0, 0, 1));
                                                                                                                                v1_88.put("maximumDailyLimit", new androidx.room.util.TableInfo$Column("maximumDailyLimit", "INTEGER", 1, 0, 0, 1));
                                                                                                                                v1_88.put("totalExecutionsTodayNumber", new androidx.room.util.TableInfo$Column("totalExecutionsTodayNumber", "INTEGER", 1, 0, 0, 1));
                                                                                                                                v1_88.put("nowDate", new androidx.room.util.TableInfo$Column("nowDate", "INTEGER", 0, 0, 0, 1));
                                                                                                                                v1_88.put("taskExpirationTime", new androidx.room.util.TableInfo$Column("taskExpirationTime", "INTEGER", 0, 0, 0, 1));
                                                                                                                                v1_88.put("chooseAppIndex", new androidx.room.util.TableInfo$Column("chooseAppIndex", "INTEGER", 1, 0, 0, 1));
                                                                                                                                v1_88.put("toDayStartNumber", new androidx.room.util.TableInfo$Column("toDayStartNumber", "INTEGER", 1, 0, 0, 1));
                                                                                                                                v1_88.put("appId", new androidx.room.util.TableInfo$Column("appId", "TEXT", 1, 0, 0, 1));
                                                                                                                                v1_88.put("taskStartType", new androidx.room.util.TableInfo$Column("taskStartType", "INTEGER", 1, 0, 0, 1));
                                                                                                                                java.util.List v9_87 = new androidx.room.util.TableInfo("open_more_hosting_setting_model", v1_88, new java.util.HashSet(0), new java.util.HashSet(0));
                                                                                                                                int v1_90 = androidx.room.util.TableInfo.read(p38, "open_more_hosting_setting_model");
                                                                                                                                if (v9_87.equals(v1_90)) {
                                                                                                                                    int v1_92 = new java.util.HashMap(28);
                                                                                                                                    v1_92.put("chatId", new androidx.room.util.TableInfo$Column("chatId", "INTEGER", 1, 1, 0, 1));
                                                                                                                                    v1_92.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 0, 0, 0, 1));
                                                                                                                                    v1_92.put("id", new androidx.room.util.TableInfo$Column("id", "TEXT", 0, 0, 0, 1));
                                                                                                                                    v1_92.put("pushType", new androidx.room.util.TableInfo$Column("pushType", "TEXT", 1, 0, 0, 1));
                                                                                                                                    v1_92.put("friendType", new androidx.room.util.TableInfo$Column("friendType", "INTEGER", 0, 0, 0, 1));
                                                                                                                                    v1_92.put("wechatType", new androidx.room.util.TableInfo$Column("wechatType", "INTEGER", 0, 0, 0, 1));
                                                                                                                                    v1_92.put("logId", new androidx.room.util.TableInfo$Column("logId", "TEXT", 1, 0, 0, 1));
                                                                                                                                    v1_92.put("msgId", new androidx.room.util.TableInfo$Column("msgId", "TEXT", 1, 0, "\'\'", 1));
                                                                                                                                    v1_92.put("isSend", new androidx.room.util.TableInfo$Column("isSend", "INTEGER", 1, 0, 0, 1));
                                                                                                                                    v1_92.put("sendStatus", new androidx.room.util.TableInfo$Column("sendStatus", "INTEGER", 1, 0, 0, 1));
                                                                                                                                    v1_92.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 0, 0, 0, 1));
                                                                                                                                    v1_92.put("failuresNumber", new androidx.room.util.TableInfo$Column("failuresNumber", "INTEGER", 1, 0, 0, 1));
                                                                                                                                    v1_92.put("isOnlyAuto", new androidx.room.util.TableInfo$Column("isOnlyAuto", "INTEGER", 1, 0, 0, 1));
                                                                                                                                    v1_92.put("cusWxId", new androidx.room.util.TableInfo$Column("cusWxId", "TEXT", 0, 0, 0, 1));
                                                                                                                                    v1_92.put("cusWxAlias", new androidx.room.util.TableInfo$Column("cusWxAlias", "TEXT", 0, 0, 0, 1));
                                                                                                                                    v1_92.put("cusPhone", new androidx.room.util.TableInfo$Column("cusPhone", "TEXT", 0, 0, 0, 1));
                                                                                                                                    v1_92.put("cusRemark", new androidx.room.util.TableInfo$Column("cusRemark", "TEXT", 0, 0, 0, 1));
                                                                                                                                    v1_92.put("cusNickName", new androidx.room.util.TableInfo$Column("cusNickName", "TEXT", 0, 0, 0, 1));
                                                                                                                                    v1_92.put("userWxId", new androidx.room.util.TableInfo$Column("userWxId", "TEXT", 0, 0, 0, 1));
                                                                                                                                    v1_92.put("userWxAlias", new androidx.room.util.TableInfo$Column("userWxAlias", "TEXT", 0, 0, 0, 1));
                                                                                                                                    v1_92.put("userWxName", new androidx.room.util.TableInfo$Column("userWxName", "TEXT", 0, 0, 0, 1));
                                                                                                                                    v1_92.put("quoteMessageNickName", new androidx.room.util.TableInfo$Column("quoteMessageNickName", "TEXT", 1, 0, "\'\'", 1));
                                                                                                                                    v1_92.put("quoteMessageCompanyNickName", new androidx.room.util.TableInfo$Column("quoteMessageCompanyNickName", "TEXT", 1, 0, "\'\'", 1));
                                                                                                                                    v1_92.put("quoteInfo", new androidx.room.util.TableInfo$Column("quoteInfo", "TEXT", 1, 0, "\'\'", 1));
                                                                                                                                    v1_92.put("sendName", new androidx.room.util.TableInfo$Column("sendName", "TEXT", 1, 0, "\'\'", 1));
                                                                                                                                    v1_92.put("sendCompanyName", new androidx.room.util.TableInfo$Column("sendCompanyName", "TEXT", 1, 0, "\'\'", 1));
                                                                                                                                    v1_92.put("msgContentList", new androidx.room.util.TableInfo$Column("msgContentList", "TEXT", 0, 0, 0, 1));
                                                                                                                                    v1_92.put("index", new androidx.room.util.TableInfo$Column("index", "INTEGER", 1, 0, 0, 1));
                                                                                                                                    androidx.room.util.TableInfo v4_60 = new java.util.HashSet(0);
                                                                                                                                    int v12_63 = new java.util.HashSet(7);
                                                                                                                                    v12_63.add(new androidx.room.util.TableInfo$Index("index_aggregate_chat_table_isSend", 0, java.util.Arrays.asList(new String[] {"isSend"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                    v12_63.add(new androidx.room.util.TableInfo$Index("index_aggregate_chat_table_userId", 0, java.util.Arrays.asList(new String[] {"userId"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                    v12_63.add(new androidx.room.util.TableInfo$Index("index_aggregate_chat_table_id", 0, java.util.Arrays.asList(new String[] {"id"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                    v12_63.add(new androidx.room.util.TableInfo$Index("index_aggregate_chat_table_pushType", 0, java.util.Arrays.asList(new String[] {"pushType"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                    v12_63.add(new androidx.room.util.TableInfo$Index("index_aggregate_chat_table_failuresNumber", 0, java.util.Arrays.asList(new String[] {"failuresNumber", "failuresNumber"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                    v12_63.add(new androidx.room.util.TableInfo$Index("index_aggregate_chat_table_isOnlyAuto", 0, java.util.Arrays.asList(new String[] {"isOnlyAuto"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                    v12_63.add(new androidx.room.util.TableInfo$Index("index_aggregate_chat_table_msgId", 0, java.util.Arrays.asList(new String[] {"msgId", "msgId"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                    java.util.List v6_164 = new androidx.room.util.TableInfo("aggregate_chat_table", v1_92, v4_60, v12_63);
                                                                                                                                    int v1_95 = androidx.room.util.TableInfo.read(p38, "aggregate_chat_table");
                                                                                                                                    if (v6_164.equals(v1_95)) {
                                                                                                                                        int v1_97 = new java.util.HashMap(4);
                                                                                                                                        v1_97.put("id", new androidx.room.util.TableInfo$Column("id", "TEXT", 1, 1, 0, 1));
                                                                                                                                        v1_97.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 0, 0, 0, 1));
                                                                                                                                        v1_97.put("chat", new androidx.room.util.TableInfo$Column("chat", "TEXT", 0, 0, 0, 1));
                                                                                                                                        v1_97.put("updateDate", new androidx.room.util.TableInfo$Column("updateDate", "INTEGER", 0, 0, 0, 1));
                                                                                                                                        java.util.List v9_109 = new androidx.room.util.TableInfo("gpt_chat_history_table", v1_97, new java.util.HashSet(0), new java.util.HashSet(0));
                                                                                                                                        int v1_99 = androidx.room.util.TableInfo.read(p38, "gpt_chat_history_table");
                                                                                                                                        if (v9_109.equals(v1_99)) {
                                                                                                                                            int v1_101 = new java.util.HashMap(21);
                                                                                                                                            v1_101.put("key", new androidx.room.util.TableInfo$Column("key", "TEXT", 1, 1, 0, 1));
                                                                                                                                            v1_101.put("addFriendSwitch", new androidx.room.util.TableInfo$Column("addFriendSwitch", "INTEGER", 1, 0, 0, 1));
                                                                                                                                            v1_101.put("addFriendCountDay", new androidx.room.util.TableInfo$Column("addFriendCountDay", "INTEGER", 1, 0, 0, 1));
                                                                                                                                            v1_101.put("addFriendCountBatch", new androidx.room.util.TableInfo$Column("addFriendCountBatch", "INTEGER", 1, 0, 0, 1));
                                                                                                                                            v1_101.put("addFriendBatchSearchCount", new androidx.room.util.TableInfo$Column("addFriendBatchSearchCount", "INTEGER", 1, 0, "0", 1));
                                                                                                                                            v1_101.put("addFriendBatchIntervalLeft", new androidx.room.util.TableInfo$Column("addFriendBatchIntervalLeft", "INTEGER", 1, 0, 0, 1));
                                                                                                                                            v1_101.put("addFriendBatchIntervalRight", new androidx.room.util.TableInfo$Column("addFriendBatchIntervalRight", "INTEGER", 1, 0, 0, 1));
                                                                                                                                            v1_101.put("autoVerifySwitch", new androidx.room.util.TableInfo$Column("autoVerifySwitch", "INTEGER", 1, 0, 0, 1));
                                                                                                                                            v1_101.put("autoVerifyCountDay", new androidx.room.util.TableInfo$Column("autoVerifyCountDay", "INTEGER", 1, 0, 0, 1));
                                                                                                                                            v1_101.put("batchMsgSwitch", new androidx.room.util.TableInfo$Column("batchMsgSwitch", "INTEGER", 1, 0, 0, 1));
                                                                                                                                            v1_101.put("batchMsgCountDay", new androidx.room.util.TableInfo$Column("batchMsgCountDay", "INTEGER", 1, 0, 0, 1));
                                                                                                                                            v1_101.put("batchMsgCountHour", new androidx.room.util.TableInfo$Column("batchMsgCountHour", "INTEGER", 1, 0, 0, 1));
                                                                                                                                            v1_101.put("batchMsgIntervalLeft", new androidx.room.util.TableInfo$Column("batchMsgIntervalLeft", "INTEGER", 1, 0, 0, 1));
                                                                                                                                            v1_101.put("batchMsgIntervalRight", new androidx.room.util.TableInfo$Column("batchMsgIntervalRight", "INTEGER", 1, 0, 0, 1));
                                                                                                                                            v1_101.put("batchMsgReceiverIntervalLeft", new androidx.room.util.TableInfo$Column("batchMsgReceiverIntervalLeft", "INTEGER", 1, 0, 0, 1));
                                                                                                                                            v1_101.put("batchMsgReceiverIntervalRight", new androidx.room.util.TableInfo$Column("batchMsgReceiverIntervalRight", "INTEGER", 1, 0, 0, 1));
                                                                                                                                            v1_101.put("assFriendCountDay", new androidx.room.util.TableInfo$Column("assFriendCountDay", "INTEGER", 1, 0, 0, 1));
                                                                                                                                            v1_101.put("assFriendCountHour", new androidx.room.util.TableInfo$Column("assFriendCountHour", "INTEGER", 1, 0, 0, 1));
                                                                                                                                            v1_101.put("assFriendIntervalLeft", new androidx.room.util.TableInfo$Column("assFriendIntervalLeft", "INTEGER", 1, 0, 0, 1));
                                                                                                                                            v1_101.put("assFriendIntervalRight", new androidx.room.util.TableInfo$Column("assFriendIntervalRight", "INTEGER", 1, 0, 0, 1));
                                                                                                                                            v1_101.put("friendCircleLikeMaxDay", new androidx.room.util.TableInfo$Column("friendCircleLikeMaxDay", "INTEGER", 1, 0, 0, 1));
                                                                                                                                            java.util.List v9_113 = new androidx.room.util.TableInfo("functional_frequency_table", v1_101, new java.util.HashSet(0), new java.util.HashSet(0));
                                                                                                                                            int v1_103 = androidx.room.util.TableInfo.read(p38, "functional_frequency_table");
                                                                                                                                            if (v9_113.equals(v1_103)) {
                                                                                                                                                int v1_105 = new java.util.HashMap(11);
                                                                                                                                                v1_105.put("wechatId", new androidx.room.util.TableInfo$Column("wechatId", "TEXT", 1, 1, 0, 1));
                                                                                                                                                v1_105.put("type", new androidx.room.util.TableInfo$Column("type", "TEXT", 1, 2, 0, 1));
                                                                                                                                                v1_105.put("dayCount", new androidx.room.util.TableInfo$Column("dayCount", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                v1_105.put("hourCount", new androidx.room.util.TableInfo$Column("hourCount", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                v1_105.put("batchCount", new androidx.room.util.TableInfo$Column("batchCount", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                v1_105.put("searchHourCount", new androidx.room.util.TableInfo$Column("searchHourCount", "INTEGER", 1, 0, "0", 1));
                                                                                                                                                v1_105.put("searchBatchCount", new androidx.room.util.TableInfo$Column("searchBatchCount", "INTEGER", 1, 0, "0", 1));
                                                                                                                                                v1_105.put("lastHourTime", new androidx.room.util.TableInfo$Column("lastHourTime", "INTEGER", 0, 0, 0, 1));
                                                                                                                                                v1_105.put("lastDayTime", new androidx.room.util.TableInfo$Column("lastDayTime", "INTEGER", 0, 0, 0, 1));
                                                                                                                                                v1_105.put("lastBatchTime", new androidx.room.util.TableInfo$Column("lastBatchTime", "INTEGER", 0, 0, 0, 1));
                                                                                                                                                v1_105.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 0, 0, 0, 1));
                                                                                                                                                java.util.List v9_115 = new androidx.room.util.TableInfo("daily_execution_frequency_table", v1_105, new java.util.HashSet(0), new java.util.HashSet(0));
                                                                                                                                                int v1_107 = androidx.room.util.TableInfo.read(p38, "daily_execution_frequency_table");
                                                                                                                                                if (v9_115.equals(v1_107)) {
                                                                                                                                                    int v1_109 = new java.util.HashMap(2);
                                                                                                                                                    v1_109.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                                                                                                                                                    v1_109.put("value", new androidx.room.util.TableInfo$Column("value", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                    java.util.List v9_117 = new androidx.room.util.TableInfo("rpa_function_table", v1_109, new java.util.HashSet(0), new java.util.HashSet(0));
                                                                                                                                                    int v1_111 = androidx.room.util.TableInfo.read(p38, "rpa_function_table");
                                                                                                                                                    if (v9_117.equals(v1_111)) {
                                                                                                                                                        int v1_113 = new java.util.HashMap(5);
                                                                                                                                                        v1_113.put("id", new androidx.room.util.TableInfo$Column("id", "TEXT", 1, 1, 0, 1));
                                                                                                                                                        v1_113.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 0, 0, 1));
                                                                                                                                                        v1_113.put("status", new androidx.room.util.TableInfo$Column("status", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                        v1_113.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                        v1_113.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                        java.util.List v9_122 = new java.util.HashSet(0);
                                                                                                                                                        String v11_72 = new java.util.HashSet(2);
                                                                                                                                                        v11_72.add(new androidx.room.util.TableInfo$Index("index_message_reply_table_status", 0, java.util.Arrays.asList(new String[] {"status"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                                        v11_72.add(new androidx.room.util.TableInfo$Index("index_message_reply_table_userId", 0, java.util.Arrays.asList(new String[] {"userId"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                                        int v2_59 = new androidx.room.util.TableInfo("message_reply_table", v1_113, v9_122, v11_72);
                                                                                                                                                        int v1_115 = androidx.room.util.TableInfo.read(p38, "message_reply_table");
                                                                                                                                                        if (v2_59.equals(v1_115)) {
                                                                                                                                                            int v1_117 = new java.util.HashMap(5);
                                                                                                                                                            v1_117.put("id", new androidx.room.util.TableInfo$Column("id", "TEXT", 1, 1, 0, 1));
                                                                                                                                                            v1_117.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 0, 0, 1));
                                                                                                                                                            v1_117.put("status", new androidx.room.util.TableInfo$Column("status", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                            v1_117.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                            v1_117.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                            int v2_67 = new java.util.HashSet(0);
                                                                                                                                                            java.util.List v9_126 = new java.util.HashSet(2);
                                                                                                                                                            v9_126.add(new androidx.room.util.TableInfo$Index("index_wechat_video_comment_message_reply_table_status", 0, java.util.Arrays.asList(new String[] {"status"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                                            v9_126.add(new androidx.room.util.TableInfo$Index("index_wechat_video_comment_message_reply_table_userId", 0, java.util.Arrays.asList(new String[] {"userId"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                                            String v11_79 = new androidx.room.util.TableInfo("wechat_video_comment_message_reply_table", v1_117, v2_67, v9_126);
                                                                                                                                                            int v1_119 = androidx.room.util.TableInfo.read(p38, "wechat_video_comment_message_reply_table");
                                                                                                                                                            if (v11_79.equals(v1_119)) {
                                                                                                                                                                int v1_121 = new java.util.HashMap(23);
                                                                                                                                                                v1_121.put("chatId", new androidx.room.util.TableInfo$Column("chatId", "INTEGER", 1, 1, 0, 1));
                                                                                                                                                                v1_121.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                v1_121.put("id", new androidx.room.util.TableInfo$Column("id", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                v1_121.put("taskKey", new androidx.room.util.TableInfo$Column("taskKey", "TEXT", 1, 0, "\'\'", 1));
                                                                                                                                                                v1_121.put("msgId", new androidx.room.util.TableInfo$Column("msgId", "TEXT", 1, 0, "\'\'", 1));
                                                                                                                                                                v1_121.put("index", new androidx.room.util.TableInfo$Column("index", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                v1_121.put("isSend", new androidx.room.util.TableInfo$Column("isSend", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                v1_121.put("sendStatus", new androidx.room.util.TableInfo$Column("sendStatus", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                v1_121.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 0, 0, 0, 1));
                                                                                                                                                                v1_121.put("videoName", new androidx.room.util.TableInfo$Column("videoName", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                v1_121.put("thirdUserId", new androidx.room.util.TableInfo$Column("thirdUserId", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                v1_121.put("thirdUserNickName", new androidx.room.util.TableInfo$Column("thirdUserNickName", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                v1_121.put("thirdFriendId", new androidx.room.util.TableInfo$Column("thirdFriendId", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                v1_121.put("thirdFriendNickName", new androidx.room.util.TableInfo$Column("thirdFriendNickName", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                v1_121.put("comment", new androidx.room.util.TableInfo$Column("comment", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                v1_121.put("privateReply", new androidx.room.util.TableInfo$Column("privateReply", "TEXT", 0, 0, 0, 1));
                                                                                                                                                                v1_121.put("commentReply", new androidx.room.util.TableInfo$Column("commentReply", "TEXT", 0, 0, 0, 1));
                                                                                                                                                                v1_121.put("isLike", new androidx.room.util.TableInfo$Column("isLike", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                v1_121.put("isFollow", new androidx.room.util.TableInfo$Column("isFollow", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                v1_121.put("failuresNumber", new androidx.room.util.TableInfo$Column("failuresNumber", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                v1_121.put("likeFrequency", new androidx.room.util.TableInfo$Column("likeFrequency", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                v1_121.put("replyFrequency", new androidx.room.util.TableInfo$Column("replyFrequency", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                v1_121.put("followFrequency", new androidx.room.util.TableInfo$Column("followFrequency", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                int v12_98 = new java.util.HashSet(0);
                                                                                                                                                                StringBuilder v13_44 = new java.util.HashSet(4);
                                                                                                                                                                v13_44.add(new androidx.room.util.TableInfo$Index("index_wechat_video_comment_aggregate_chat_table_userId", 0, java.util.Arrays.asList(new String[] {"userId"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                                                v13_44.add(new androidx.room.util.TableInfo$Index("index_wechat_video_comment_aggregate_chat_table_id", 0, java.util.Arrays.asList(new String[] {"id"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                                                v13_44.add(new androidx.room.util.TableInfo$Index("index_wechat_video_comment_aggregate_chat_table_isSend", 0, java.util.Arrays.asList(new String[] {"isSend"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                                                v13_44.add(new androidx.room.util.TableInfo$Index("index_wechat_video_comment_aggregate_chat_table_failuresNumber", 0, java.util.Arrays.asList(new String[] {"failuresNumber", "failuresNumber"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                                                String v3_63 = new androidx.room.util.TableInfo("wechat_video_comment_aggregate_chat_table", v1_121, v12_98, v13_44);
                                                                                                                                                                int v1_123 = androidx.room.util.TableInfo.read(p38, "wechat_video_comment_aggregate_chat_table");
                                                                                                                                                                if (v3_63.equals(v1_123)) {
                                                                                                                                                                    int v1_125 = new java.util.HashMap(10);
                                                                                                                                                                    v1_125.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                                                                                                                                                                    v1_125.put("msgId", new androidx.room.util.TableInfo$Column("msgId", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                    v1_125.put("roomId", new androidx.room.util.TableInfo$Column("roomId", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                    v1_125.put("roomName", new androidx.room.util.TableInfo$Column("roomName", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                    v1_125.put("sendId", new androidx.room.util.TableInfo$Column("sendId", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                    v1_125.put("sendName", new androidx.room.util.TableInfo$Column("sendName", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                    v1_125.put("content", new androidx.room.util.TableInfo$Column("content", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                    v1_125.put("contentReply", new androidx.room.util.TableInfo$Column("contentReply", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                    v1_125.put("isSend", new androidx.room.util.TableInfo$Column("isSend", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                    v1_125.put("time", new androidx.room.util.TableInfo$Column("time", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                    String v11_103 = new androidx.room.util.TableInfo("wechat_room_msg_all", v1_125, new java.util.HashSet(0), new java.util.HashSet(0));
                                                                                                                                                                    int v1_127 = androidx.room.util.TableInfo.read(p38, "wechat_room_msg_all");
                                                                                                                                                                    if (v11_103.equals(v1_127)) {
                                                                                                                                                                        int v1_129 = new java.util.HashMap(12);
                                                                                                                                                                        v1_129.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                                                                                                                                                                        v1_129.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                        v1_129.put("type", new androidx.room.util.TableInfo$Column("type", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                        v1_129.put("thirdUserId", new androidx.room.util.TableInfo$Column("thirdUserId", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                        v1_129.put("thirdUserNickName", new androidx.room.util.TableInfo$Column("thirdUserNickName", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                        v1_129.put("thirdFriendId", new androidx.room.util.TableInfo$Column("thirdFriendId", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                        v1_129.put("thirdFriendNickName", new androidx.room.util.TableInfo$Column("thirdFriendNickName", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                        v1_129.put("msgType", new androidx.room.util.TableInfo$Column("msgType", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                        v1_129.put("content", new androidx.room.util.TableInfo$Column("content", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                        v1_129.put("time", new androidx.room.util.TableInfo$Column("time", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                        v1_129.put("role", new androidx.room.util.TableInfo$Column("role", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                        v1_129.put("uploadStatus", new androidx.room.util.TableInfo$Column("uploadStatus", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                        int v10_85 = new java.util.HashSet(0);
                                                                                                                                                                        String v11_115 = new java.util.HashSet(3);
                                                                                                                                                                        v11_115.add(new androidx.room.util.TableInfo$Index("idx_user_type_time", 0, java.util.Arrays.asList(new String[] {"userId", "type", "time"})), java.util.Arrays.asList(new String[] {"ASC", "ASC", "ASC"}))));
                                                                                                                                                                        v11_115.add(new androidx.room.util.TableInfo$Index("idx_user_friend_time", 0, java.util.Arrays.asList(new String[] {"userId", "thirdFriendId", "time"})), java.util.Arrays.asList(new String[] {"ASC", "ASC", "ASC"}))));
                                                                                                                                                                        v11_115.add(new androidx.room.util.TableInfo$Index("idx_user_id", 0, java.util.Arrays.asList(new String[] {"userId"})), java.util.Arrays.asList(new String[] {"ASC"}))));
                                                                                                                                                                        String v3_91 = new androidx.room.util.TableInfo("ai_analysis_history_chats_table", v1_129, v10_85, v11_115);
                                                                                                                                                                        int v1_131 = androidx.room.util.TableInfo.read(p38, "ai_analysis_history_chats_table");
                                                                                                                                                                        if (v3_91.equals(v1_131)) {
                                                                                                                                                                            int v1_133 = new java.util.HashMap(5);
                                                                                                                                                                            v1_133.put("id", new androidx.room.util.TableInfo$Column("id", "TEXT", 1, 1, 0, 1));
                                                                                                                                                                            v1_133.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                            v1_133.put("status", new androidx.room.util.TableInfo$Column("status", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                            v1_133.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                            v1_133.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                            String v3_99 = new java.util.HashSet(0);
                                                                                                                                                                            int v10_87 = new java.util.HashSet(2);
                                                                                                                                                                            v10_87.add(new androidx.room.util.TableInfo$Index("index_tiktok_video_comment_message_reply_table_status", 0, java.util.Arrays.asList(new String[] {"status"})), java.util.Arrays.asList(new String[] {"ASC"}))));
                                                                                                                                                                            v10_87.add(new androidx.room.util.TableInfo$Index("index_tiktok_video_comment_message_reply_table_userId", 0, java.util.Arrays.asList(new String[] {"userId"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                                                            String v11_121 = new androidx.room.util.TableInfo("tiktok_video_comment_message_reply_table", v1_133, v3_99, v10_87);
                                                                                                                                                                            int v1_135 = androidx.room.util.TableInfo.read(p38, "tiktok_video_comment_message_reply_table");
                                                                                                                                                                            if (v11_121.equals(v1_135)) {
                                                                                                                                                                                int v1_137 = new java.util.HashMap(26);
                                                                                                                                                                                v1_137.put("chatId", new androidx.room.util.TableInfo$Column("chatId", "INTEGER", 1, 1, 0, 1));
                                                                                                                                                                                v1_137.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                v1_137.put("id", new androidx.room.util.TableInfo$Column("id", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                v1_137.put("taskKey", new androidx.room.util.TableInfo$Column("taskKey", "TEXT", 1, 0, "\'\'", 1));
                                                                                                                                                                                v1_137.put("msgId", new androidx.room.util.TableInfo$Column("msgId", "TEXT", 1, 0, "\'\'", 1));
                                                                                                                                                                                v1_137.put("index", new androidx.room.util.TableInfo$Column("index", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                v1_137.put("isSend", new androidx.room.util.TableInfo$Column("isSend", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                v1_137.put("sendStatus", new androidx.room.util.TableInfo$Column("sendStatus", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                v1_137.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 0, 0, 0, 1));
                                                                                                                                                                                v1_137.put("videoName", new androidx.room.util.TableInfo$Column("videoName", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                v1_137.put("thirdUserId", new androidx.room.util.TableInfo$Column("thirdUserId", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                v1_137.put("thirdUserNickName", new androidx.room.util.TableInfo$Column("thirdUserNickName", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                v1_137.put("thirdFriendId", new androidx.room.util.TableInfo$Column("thirdFriendId", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                v1_137.put("thirdFriendNickName", new androidx.room.util.TableInfo$Column("thirdFriendNickName", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                v1_137.put("comment", new androidx.room.util.TableInfo$Column("comment", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                v1_137.put("privateReply", new androidx.room.util.TableInfo$Column("privateReply", "TEXT", 0, 0, 0, 1));
                                                                                                                                                                                v1_137.put("commentReply", new androidx.room.util.TableInfo$Column("commentReply", "TEXT", 0, 0, 0, 1));
                                                                                                                                                                                v1_137.put("isLike", new androidx.room.util.TableInfo$Column("isLike", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                v1_137.put("isFollow", new androidx.room.util.TableInfo$Column("isFollow", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                v1_137.put("oneClickLeadStatus", new androidx.room.util.TableInfo$Column("oneClickLeadStatus", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                v1_137.put("businessToolStatus", new androidx.room.util.TableInfo$Column("businessToolStatus", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                v1_137.put("businessToolName", new androidx.room.util.TableInfo$Column("businessToolName", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                v1_137.put("failuresNumber", new androidx.room.util.TableInfo$Column("failuresNumber", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                v1_137.put("likeFrequency", new androidx.room.util.TableInfo$Column("likeFrequency", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                v1_137.put("replyFrequency", new androidx.room.util.TableInfo$Column("replyFrequency", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                v1_137.put("followFrequency", new androidx.room.util.TableInfo$Column("followFrequency", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                int v12_138 = new java.util.HashSet(0);
                                                                                                                                                                                StringBuilder v13_57 = new java.util.HashSet(4);
                                                                                                                                                                                v13_57.add(new androidx.room.util.TableInfo$Index("index_tiktok_video_comment_aggregate_chat_table_userId", 0, java.util.Arrays.asList(new String[] {"userId"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                                                                v13_57.add(new androidx.room.util.TableInfo$Index("index_tiktok_video_comment_aggregate_chat_table_id", 0, java.util.Arrays.asList(new String[] {"id"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                                                                v13_57.add(new androidx.room.util.TableInfo$Index("index_tiktok_video_comment_aggregate_chat_table_isSend", 0, java.util.Arrays.asList(new String[] {"isSend"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                                                                v13_57.add(new androidx.room.util.TableInfo$Index("index_tiktok_video_comment_aggregate_chat_table_failuresNumber", 0, java.util.Arrays.asList(new String[] {"failuresNumber", "failuresNumber"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                                                                androidx.room.util.TableInfo v4_126 = new androidx.room.util.TableInfo("tiktok_video_comment_aggregate_chat_table", v1_137, v12_138, v13_57);
                                                                                                                                                                                int v1_139 = androidx.room.util.TableInfo.read(p38, "tiktok_video_comment_aggregate_chat_table");
                                                                                                                                                                                if (v4_126.equals(v1_139)) {
                                                                                                                                                                                    int v1_141 = new java.util.HashMap(30);
                                                                                                                                                                                    v1_141.put("chatId", new androidx.room.util.TableInfo$Column("chatId", "INTEGER", 1, 1, 0, 1));
                                                                                                                                                                                    v1_141.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                    v1_141.put("id", new androidx.room.util.TableInfo$Column("id", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                    v1_141.put("taskKey", new androidx.room.util.TableInfo$Column("taskKey", "TEXT", 1, 0, "\'\'", 1));
                                                                                                                                                                                    v1_141.put("msgId", new androidx.room.util.TableInfo$Column("msgId", "TEXT", 1, 0, "\'\'", 1));
                                                                                                                                                                                    v1_141.put("index", new androidx.room.util.TableInfo$Column("index", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                    v1_141.put("isSend", new androidx.room.util.TableInfo$Column("isSend", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                    v1_141.put("sendStatus", new androidx.room.util.TableInfo$Column("sendStatus", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                    v1_141.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 0, 0, 0, 1));
                                                                                                                                                                                    v1_141.put("videoName", new androidx.room.util.TableInfo$Column("videoName", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                    v1_141.put("thirdUserId", new androidx.room.util.TableInfo$Column("thirdUserId", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                    v1_141.put("thirdUserNickName", new androidx.room.util.TableInfo$Column("thirdUserNickName", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                    v1_141.put("thirdFriendId", new androidx.room.util.TableInfo$Column("thirdFriendId", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                    v1_141.put("thirdFriendNickName", new androidx.room.util.TableInfo$Column("thirdFriendNickName", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                    v1_141.put("comment", new androidx.room.util.TableInfo$Column("comment", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                    v1_141.put("privateReply", new androidx.room.util.TableInfo$Column("privateReply", "TEXT", 0, 0, 0, 1));
                                                                                                                                                                                    v1_141.put("commentReply", new androidx.room.util.TableInfo$Column("commentReply", "TEXT", 0, 0, 0, 1));
                                                                                                                                                                                    v1_141.put("isLike", new androidx.room.util.TableInfo$Column("isLike", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                    v1_141.put("isFollow", new androidx.room.util.TableInfo$Column("isFollow", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                    v1_141.put("oneClickLeadStatus", new androidx.room.util.TableInfo$Column("oneClickLeadStatus", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                    v1_141.put("businessToolStatus", new androidx.room.util.TableInfo$Column("businessToolStatus", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                    v1_141.put("businessToolName", new androidx.room.util.TableInfo$Column("businessToolName", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                    v1_141.put("failuresNumber", new androidx.room.util.TableInfo$Column("failuresNumber", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                    v1_141.put("likeFrequency", new androidx.room.util.TableInfo$Column("likeFrequency", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                    v1_141.put("replyFrequency", new androidx.room.util.TableInfo$Column("replyFrequency", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                    v1_141.put("followFrequency", new androidx.room.util.TableInfo$Column("followFrequency", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                    v1_141.put("platform", new androidx.room.util.TableInfo$Column("platform", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                    v1_141.put("replyCommentPmEnabled", new androidx.room.util.TableInfo$Column("replyCommentPmEnabled", "INTEGER", 1, 0, "0", 1));
                                                                                                                                                                                    v1_141.put("replyCommentPmType", new androidx.room.util.TableInfo$Column("replyCommentPmType", "INTEGER", 1, 0, "0", 1));
                                                                                                                                                                                    v1_141.put("replyCommentPmContent", new androidx.room.util.TableInfo$Column("replyCommentPmContent", "TEXT", 1, 0, "\'\'", 1));
                                                                                                                                                                                    int v2_101 = new java.util.HashSet(0);
                                                                                                                                                                                    androidx.room.util.TableInfo v4_156 = new java.util.HashSet(4);
                                                                                                                                                                                    v4_156.add(new androidx.room.util.TableInfo$Index("index_xhs_video_comment_aggregate_chat_table_userId", 0, java.util.Arrays.asList(new String[] {"userId"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                                                                    v4_156.add(new androidx.room.util.TableInfo$Index("index_xhs_video_comment_aggregate_chat_table_id", 0, java.util.Arrays.asList(new String[] {"id"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                                                                    v4_156.add(new androidx.room.util.TableInfo$Index("index_xhs_video_comment_aggregate_chat_table_isSend", 0, java.util.Arrays.asList(new String[] {"isSend"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                                                                    v4_156.add(new androidx.room.util.TableInfo$Index("index_xhs_video_comment_aggregate_chat_table_failuresNumber", 0, java.util.Arrays.asList(new String[] {"failuresNumber"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                                                                    java.util.List v6_231 = new androidx.room.util.TableInfo("xhs_video_comment_aggregate_chat_table", v1_141, v2_101, v4_156);
                                                                                                                                                                                    int v1_147 = androidx.room.util.TableInfo.read(p38, "xhs_video_comment_aggregate_chat_table");
                                                                                                                                                                                    if (v6_231.equals(v1_147)) {
                                                                                                                                                                                        int v1_149 = new java.util.HashMap(5);
                                                                                                                                                                                        v1_149.put("id", new androidx.room.util.TableInfo$Column("id", "TEXT", 1, 1, 0, 1));
                                                                                                                                                                                        v1_149.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                        v1_149.put("status", new androidx.room.util.TableInfo$Column("status", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                        v1_149.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                        v1_149.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                        int v2_110 = new java.util.HashSet(0);
                                                                                                                                                                                        int v10_99 = new java.util.HashSet(2);
                                                                                                                                                                                        v10_99.add(new androidx.room.util.TableInfo$Index("index_xhs_video_comment_message_reply_table_status", 0, java.util.Arrays.asList(new String[] {"status"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                                                                        v10_99.add(new androidx.room.util.TableInfo$Index("index_xhs_video_comment_message_reply_table_userId", 0, java.util.Arrays.asList(new String[] {"userId"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                                                                        androidx.room.util.TableInfo v4_163 = new androidx.room.util.TableInfo("xhs_video_comment_message_reply_table", v1_149, v2_110, v10_99);
                                                                                                                                                                                        int v1_151 = androidx.room.util.TableInfo.read(p38, "xhs_video_comment_message_reply_table");
                                                                                                                                                                                        if (v4_163.equals(v1_151)) {
                                                                                                                                                                                            int v1_153 = new java.util.HashMap(22);
                                                                                                                                                                                            v1_153.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                                                                                                                                                                                            v1_153.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                            v1_153.put("senderName", new androidx.room.util.TableInfo$Column("senderName", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                            v1_153.put("messageContent", new androidx.room.util.TableInfo$Column("messageContent", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                            v1_153.put("notificationUserId", new androidx.room.util.TableInfo$Column("notificationUserId", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                            v1_153.put("wechatInstanceNumber", new androidx.room.util.TableInfo$Column("wechatInstanceNumber", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                            v1_153.put("compositeKey", new androidx.room.util.TableInfo$Column("compositeKey", "TEXT", 0, 0, 0, 1));
                                                                                                                                                                                            v1_153.put("packageName", new androidx.room.util.TableInfo$Column("packageName", "TEXT", 0, 0, 0, 1));
                                                                                                                                                                                            v1_153.put("originalNotificationKey", new androidx.room.util.TableInfo$Column("originalNotificationKey", "TEXT", 0, 0, 0, 1));
                                                                                                                                                                                            v1_153.put("messageType", new androidx.room.util.TableInfo$Column("messageType", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                            v1_153.put("exceptionType", new androidx.room.util.TableInfo$Column("exceptionType", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                            v1_153.put("groupName", new androidx.room.util.TableInfo$Column("groupName", "TEXT", 0, 0, 0, 1));
                                                                                                                                                                                            v1_153.put("receiveTime", new androidx.room.util.TableInfo$Column("receiveTime", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                            v1_153.put("notificationPostTime", new androidx.room.util.TableInfo$Column("notificationPostTime", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                            v1_153.put("isCloneApp", new androidx.room.util.TableInfo$Column("isCloneApp", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                            v1_153.put("userHandle", new androidx.room.util.TableInfo$Column("userHandle", "TEXT", 0, 0, 0, 1));
                                                                                                                                                                                            v1_153.put("notificationId", new androidx.room.util.TableInfo$Column("notificationId", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                            v1_153.put("remark", new androidx.room.util.TableInfo$Column("remark", "TEXT", 0, 0, 0, 1));
                                                                                                                                                                                            v1_153.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                            v1_153.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                            v1_153.put("failCount", new androidx.room.util.TableInfo$Column("failCount", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                            v1_153.put("saveState", new androidx.room.util.TableInfo$Column("saveState", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                            int v2_136 = new java.util.HashSet(0);
                                                                                                                                                                                            androidx.room.util.TableInfo v4_183 = new java.util.HashSet(10);
                                                                                                                                                                                            v4_183.add(new androidx.room.util.TableInfo$Index("index_notification_message_table_compositeKey", 0, java.util.Arrays.asList(new String[] {"compositeKey"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                                                                            v4_183.add(new androidx.room.util.TableInfo$Index("index_notification_message_table_notificationUserId", 0, java.util.Arrays.asList(new String[] {"notificationUserId"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                                                                            v4_183.add(new androidx.room.util.TableInfo$Index("index_notification_message_table_wechatInstanceNumber", 0, java.util.Arrays.asList(new String[] {"wechatInstanceNumber"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                                                                            v4_183.add(new androidx.room.util.TableInfo$Index("index_notification_message_table_senderName", 0, java.util.Arrays.asList(new String[] {"senderName"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                                                                            v4_183.add(new androidx.room.util.TableInfo$Index("index_notification_message_table_messageType", 0, java.util.Arrays.asList(new String[] {"messageType"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                                                                            v4_183.add(new androidx.room.util.TableInfo$Index("index_notification_message_table_exceptionType", 0, java.util.Arrays.asList(new String[] {"exceptionType"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                                                                            v4_183.add(new androidx.room.util.TableInfo$Index("index_notification_message_table_isCloneApp", 0, java.util.Arrays.asList(new String[] {"isCloneApp"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                                                                            v4_183.add(new androidx.room.util.TableInfo$Index("index_notification_message_table_receiveTime", 0, java.util.Arrays.asList(new String[] {"receiveTime"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                                                                            v4_183.add(new androidx.room.util.TableInfo$Index("index_notification_message_table_failCount", 0, java.util.Arrays.asList(new String[] {"failCount"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                                                                            v4_183.add(new androidx.room.util.TableInfo$Index("index_notification_message_table_saveState", 0, java.util.Arrays.asList(new String[] {"saveState"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                                                                                                                                            int v10_122 = new androidx.room.util.TableInfo("notification_message_table", v1_153, v2_136, v4_183);
                                                                                                                                                                                            int v1_155 = androidx.room.util.TableInfo.read(p38, "notification_message_table");
                                                                                                                                                                                            if (v10_122.equals(v1_155)) {
                                                                                                                                                                                                int v1_157 = new java.util.HashMap(12);
                                                                                                                                                                                                v1_157.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                                                                                                                                                                                                v1_157.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                                v1_157.put("senderName", new androidx.room.util.TableInfo$Column("senderName", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                                v1_157.put("isCloneApp", new androidx.room.util.TableInfo$Column("isCloneApp", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                                v1_157.put("isMatchKeyword", new androidx.room.util.TableInfo$Column("isMatchKeyword", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                                v1_157.put("fuzzyKeywords", new androidx.room.util.TableInfo$Column("fuzzyKeywords", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                                v1_157.put("exactKeywords", new androidx.room.util.TableInfo$Column("exactKeywords", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                                v1_157.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                                v1_157.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                                v1_157.put("msgCount", new androidx.room.util.TableInfo$Column("msgCount", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                                v1_157.put("replyId", new androidx.room.util.TableInfo$Column("replyId", "TEXT", 1, 0, "\'\'", 1));
                                                                                                                                                                                                v1_157.put("defReplyId", new androidx.room.util.TableInfo$Column("defReplyId", "TEXT", 1, 0, "\'\'", 1));
                                                                                                                                                                                                int v2_152 = new java.util.HashSet(0);
                                                                                                                                                                                                androidx.room.util.TableInfo v4_193 = new java.util.HashSet(2);
                                                                                                                                                                                                v4_193.add(new androidx.room.util.TableInfo$Index("index_notification_message_pending_reply_table_userId_senderName_isCloneApp_createTime", 0, java.util.Arrays.asList(new String[] {"userId", "senderName", "isCloneApp", "createTime"})), java.util.Arrays.asList(new String[] {"ASC", "ASC", "ASC", "ASC"}))));
                                                                                                                                                                                                v4_193.add(new androidx.room.util.TableInfo$Index("index_notification_message_pending_reply_table_userId_senderName_isCloneApp", 1, java.util.Arrays.asList(new String[] {"userId", "senderName", "isCloneApp"})), java.util.Arrays.asList(new String[] {"ASC", "ASC", "ASC"}))));
                                                                                                                                                                                                int v10_128 = new androidx.room.util.TableInfo("notification_message_pending_reply_table", v1_157, v2_152, v4_193);
                                                                                                                                                                                                int v1_159 = androidx.room.util.TableInfo.read(p38, "notification_message_pending_reply_table");
                                                                                                                                                                                                if (v10_128.equals(v1_159)) {
                                                                                                                                                                                                    int v1_161 = new java.util.HashMap(13);
                                                                                                                                                                                                    v1_161.put("dayKey", new androidx.room.util.TableInfo$Column("dayKey", "TEXT", 1, 1, 0, 1));
                                                                                                                                                                                                    v1_161.put("createdAt", new androidx.room.util.TableInfo$Column("createdAt", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                                    v1_161.put("updatedAt", new androidx.room.util.TableInfo$Column("updatedAt", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                                    v1_161.put("crashCount", new androidx.room.util.TableInfo$Column("crashCount", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                                    v1_161.put("scriptErrorCount", new androidx.room.util.TableInfo$Column("scriptErrorCount", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                                    v1_161.put("errorCount", new androidx.room.util.TableInfo$Column("errorCount", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                                    v1_161.put("uploadStatus", new androidx.room.util.TableInfo$Column("uploadStatus", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                                    v1_161.put("uploadTrigger", new androidx.room.util.TableInfo$Column("uploadTrigger", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                                    v1_161.put("uploadTryCount", new androidx.room.util.TableInfo$Column("uploadTryCount", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                                    v1_161.put("lastUploadTime", new androidx.room.util.TableInfo$Column("lastUploadTime", "INTEGER", 0, 0, 0, 1));
                                                                                                                                                                                                    v1_161.put("appVersionCode", new androidx.room.util.TableInfo$Column("appVersionCode", "INTEGER", 0, 0, 0, 1));
                                                                                                                                                                                                    v1_161.put("appVersionName", new androidx.room.util.TableInfo$Column("appVersionName", "TEXT", 0, 0, 0, 1));
                                                                                                                                                                                                    v1_161.put("deviceModel", new androidx.room.util.TableInfo$Column("deviceModel", "TEXT", 0, 0, 0, 1));
                                                                                                                                                                                                    int v2_169 = new java.util.HashSet(0);
                                                                                                                                                                                                    androidx.room.util.TableInfo v4_208 = new java.util.HashSet(2);
                                                                                                                                                                                                    v4_208.add(new androidx.room.util.TableInfo$Index("index_crash_log_upload_tab_uploadStatus", 0, java.util.Arrays.asList(new String[] {"uploadStatus"})), java.util.Arrays.asList(new String[] {"ASC"}))));
                                                                                                                                                                                                    v4_208.add(new androidx.room.util.TableInfo$Index("index_crash_log_upload_tab_updatedAt", 0, java.util.Arrays.asList(new String[] {"updatedAt"})), java.util.Arrays.asList(new String[] {"ASC"}))));
                                                                                                                                                                                                    int v10_134 = new androidx.room.util.TableInfo("crash_log_upload_tab", v1_161, v2_169, v4_208);
                                                                                                                                                                                                    int v1_166 = androidx.room.util.TableInfo.read(p38, "crash_log_upload_tab");
                                                                                                                                                                                                    if (v10_134.equals(v1_166)) {
                                                                                                                                                                                                        int v1_168 = new java.util.HashMap(10);
                                                                                                                                                                                                        v1_168.put("recordDate", new androidx.room.util.TableInfo$Column("recordDate", "TEXT", 1, 3, 0, 1));
                                                                                                                                                                                                        v1_168.put("clickType", new androidx.room.util.TableInfo$Column("clickType", "INTEGER", 1, 1, 0, 1));
                                                                                                                                                                                                        v1_168.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 4, 0, 1));
                                                                                                                                                                                                        v1_168.put("functionKey", new androidx.room.util.TableInfo$Column("functionKey", "TEXT", 1, 2, 0, 1));
                                                                                                                                                                                                        v1_168.put("clickCount", new androidx.room.util.TableInfo$Column("clickCount", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                                        v1_168.put("taskOnSuccess", new androidx.room.util.TableInfo$Column("taskOnSuccess", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                                        v1_168.put("taskOnError", new androidx.room.util.TableInfo$Column("taskOnError", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                                        v1_168.put("taskOnCancel", new androidx.room.util.TableInfo$Column("taskOnCancel", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                                        v1_168.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                                        v1_168.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                                        int v10_136 = new androidx.room.util.TableInfo("function_click_statistics_table", v1_168, new java.util.HashSet(0), new java.util.HashSet(0));
                                                                                                                                                                                                        int v1_171 = androidx.room.util.TableInfo.read(p38, "function_click_statistics_table");
                                                                                                                                                                                                        if (v10_136.equals(v1_171)) {
                                                                                                                                                                                                            int v1_173 = new java.util.HashMap(5);
                                                                                                                                                                                                            v1_173.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 2, 0, 1));
                                                                                                                                                                                                            v1_173.put("taskKey", new androidx.room.util.TableInfo$Column("taskKey", "TEXT", 1, 1, 0, 1));
                                                                                                                                                                                                            v1_173.put("taskEntityJson", new androidx.room.util.TableInfo$Column("taskEntityJson", "TEXT", 0, 0, 0, 1));
                                                                                                                                                                                                            v1_173.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                                            v1_173.put("taskTypeQ", new androidx.room.util.TableInfo$Column("taskTypeQ", "TEXT", 1, 0, "\'1\'", 1));
                                                                                                                                                                                                            androidx.room.util.TableInfo v4_219 = new androidx.room.util.TableInfo("task_windows_table", v1_173, new java.util.HashSet(0), new java.util.HashSet(0));
                                                                                                                                                                                                            int v1_175 = androidx.room.util.TableInfo.read(p38, "task_windows_table");
                                                                                                                                                                                                            if (v4_219.equals(v1_175)) {
                                                                                                                                                                                                                int v1_177 = new java.util.HashMap(8);
                                                                                                                                                                                                                v1_177.put("key", new androidx.room.util.TableInfo$Column("key", "TEXT", 1, 1, 0, 1));
                                                                                                                                                                                                                v1_177.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                                                v1_177.put("authorName", new androidx.room.util.TableInfo$Column("authorName", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                                                v1_177.put("videoDesc", new androidx.room.util.TableInfo$Column("videoDesc", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                                                v1_177.put("commentNick", new androidx.room.util.TableInfo$Column("commentNick", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                                                v1_177.put("commentContent", new androidx.room.util.TableInfo$Column("commentContent", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                                                v1_177.put("replyContent", new androidx.room.util.TableInfo$Column("replyContent", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                                                v1_177.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                                                int v2_204 = new java.util.HashSet(0);
                                                                                                                                                                                                                String v3_118 = new java.util.HashSet(1);
                                                                                                                                                                                                                v3_118.add(new androidx.room.util.TableInfo$Index("index_tiktok_reply_comment_history_table_userId", 0, java.util.Arrays.asList(new String[] {"userId"})), java.util.Arrays.asList(new String[] {"ASC"}))));
                                                                                                                                                                                                                androidx.room.util.TableInfo v4_224 = new androidx.room.util.TableInfo("tiktok_reply_comment_history_table", v1_177, v2_204, v3_118);
                                                                                                                                                                                                                int v1_179 = androidx.room.util.TableInfo.read(p38, "tiktok_reply_comment_history_table");
                                                                                                                                                                                                                if (v4_224.equals(v1_179)) {
                                                                                                                                                                                                                    int v1_181 = new java.util.HashMap(12);
                                                                                                                                                                                                                    v1_181.put("id", new androidx.room.util.TableInfo$Column("id", "TEXT", 1, 1, 0, 1));
                                                                                                                                                                                                                    v1_181.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                                                    v1_181.put("title", new androidx.room.util.TableInfo$Column("title", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                                                    v1_181.put("groupId", new androidx.room.util.TableInfo$Column("groupId", "INTEGER", 0, 0, 0, 1));
                                                                                                                                                                                                                    v1_181.put("groupName", new androidx.room.util.TableInfo$Column("groupName", "TEXT", 0, 0, 0, 1));
                                                                                                                                                                                                                    v1_181.put("phraseryType", new androidx.room.util.TableInfo$Column("phraseryType", "INTEGER", 0, 0, 0, 1));
                                                                                                                                                                                                                    v1_181.put("supportMoments", new androidx.room.util.TableInfo$Column("supportMoments", "INTEGER", 0, 0, 0, 1));
                                                                                                                                                                                                                    v1_181.put("materialTimeEnabled", new androidx.room.util.TableInfo$Column("materialTimeEnabled", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                                                    v1_181.put("materialStartTime", new androidx.room.util.TableInfo$Column("materialStartTime", "TEXT", 0, 0, 0, 1));
                                                                                                                                                                                                                    v1_181.put("materialEndTime", new androidx.room.util.TableInfo$Column("materialEndTime", "TEXT", 0, 0, 0, 1));
                                                                                                                                                                                                                    v1_181.put("payload", new androidx.room.util.TableInfo$Column("payload", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                                                    v1_181.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "TEXT", 0, 0, 0, 1));
                                                                                                                                                                                                                    int v2_220 = new java.util.HashSet(0);
                                                                                                                                                                                                                    String v3_128 = new java.util.HashSet(1);
                                                                                                                                                                                                                    v3_128.add(new androidx.room.util.TableInfo$Index("index_new_phrasery_material_table_userId", 0, java.util.Arrays.asList(new String[] {"userId"})), java.util.Arrays.asList(new String[] {"ASC"}))));
                                                                                                                                                                                                                    androidx.room.util.TableInfo v4_229 = new androidx.room.util.TableInfo("new_phrasery_material_table", v1_181, v2_220, v3_128);
                                                                                                                                                                                                                    int v1_183 = androidx.room.util.TableInfo.read(p38, "new_phrasery_material_table");
                                                                                                                                                                                                                    if (v4_229.equals(v1_183)) {
                                                                                                                                                                                                                        int v1_185 = new java.util.HashMap(5);
                                                                                                                                                                                                                        v1_185.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                                                                                                                                                                                                                        v1_185.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                                                        v1_185.put("materialId", new androidx.room.util.TableInfo$Column("materialId", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                                                        v1_185.put("fieldType", new androidx.room.util.TableInfo$Column("fieldType", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                                                        v1_185.put("text", new androidx.room.util.TableInfo$Column("text", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                                                        int v2_229 = new java.util.HashSet(1);
                                                                                                                                                                                                                        v2_229.add(new androidx.room.util.TableInfo$ForeignKey("new_phrasery_material_table", "CASCADE", "NO ACTION", java.util.Arrays.asList(new String[] {"materialId"})), java.util.Arrays.asList(new String[] {"id"}))));
                                                                                                                                                                                                                        String v3_139 = new java.util.HashSet(2);
                                                                                                                                                                                                                        v3_139.add(new androidx.room.util.TableInfo$Index("index_new_phrasery_match_text_table_userId", 0, java.util.Arrays.asList(new String[] {"userId"})), java.util.Arrays.asList(new String[] {"ASC"}))));
                                                                                                                                                                                                                        v3_139.add(new androidx.room.util.TableInfo$Index("index_new_phrasery_match_text_table_materialId", 0, java.util.Arrays.asList(new String[] {"materialId"})), java.util.Arrays.asList(new String[] {"ASC"}))));
                                                                                                                                                                                                                        androidx.room.util.TableInfo v4_235 = new androidx.room.util.TableInfo("new_phrasery_match_text_table", v1_185, v2_229, v3_139);
                                                                                                                                                                                                                        int v1_187 = androidx.room.util.TableInfo.read(p38, "new_phrasery_match_text_table");
                                                                                                                                                                                                                        if (v4_235.equals(v1_187)) {
                                                                                                                                                                                                                            int v1_189 = new java.util.HashMap(7);
                                                                                                                                                                                                                            v1_189.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                                                                                                                                                                                                                            v1_189.put("userId", new androidx.room.util.TableInfo$Column("userId", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                                                            v1_189.put("materialId", new androidx.room.util.TableInfo$Column("materialId", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                                                            v1_189.put("fieldType", new androidx.room.util.TableInfo$Column("fieldType", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                                                            v1_189.put("matchedText", new androidx.room.util.TableInfo$Column("matchedText", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                                                            v1_189.put("messageDigest", new androidx.room.util.TableInfo$Column("messageDigest", "TEXT", 1, 0, 0, 1));
                                                                                                                                                                                                                            v1_189.put("hitTime", new androidx.room.util.TableInfo$Column("hitTime", "INTEGER", 1, 0, 0, 1));
                                                                                                                                                                                                                            int v2_239 = new java.util.HashSet(0);
                                                                                                                                                                                                                            String v3_146 = new java.util.HashSet(1);
                                                                                                                                                                                                                            v3_146.add(new androidx.room.util.TableInfo$Index("index_new_phrasery_hit_log_table_userId", 0, java.util.Arrays.asList(new String[] {"userId"})), java.util.Arrays.asList(new String[] {"ASC"}))));
                                                                                                                                                                                                                            androidx.room.util.TableInfo v4_240 = new androidx.room.util.TableInfo("new_phrasery_hit_log_table", v1_189, v2_239, v3_146);
                                                                                                                                                                                                                            androidx.room.RoomOpenHelper$ValidationResult v0_1 = androidx.room.util.TableInfo.read(p38, "new_phrasery_hit_log_table");
                                                                                                                                                                                                                            if (v4_240.equals(v0_1)) {
                                                                                                                                                                                                                                return new androidx.room.RoomOpenHelper$ValidationResult(1, 0);
                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                int v2_242 = new StringBuilder();
                                                                                                                                                                                                                                v2_242.append("new_phrasery_hit_log_table(com.yunke.repository.db.table.NewPhraseryHitLogModel).\n Expected:\n");
                                                                                                                                                                                                                                v2_242.append(v4_240);
                                                                                                                                                                                                                                v2_242.append("\n Found:\n");
                                                                                                                                                                                                                                v2_242.append(v0_1);
                                                                                                                                                                                                                                return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_242.toString());
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                            int v2_244 = new StringBuilder();
                                                                                                                                                                                                                            v2_244.append("new_phrasery_match_text_table(com.yunke.repository.db.table.NewPhraseryMatchTextModel).\n Expected:\n");
                                                                                                                                                                                                                            v2_244.append(v4_235);
                                                                                                                                                                                                                            v2_244.append("\n Found:\n");
                                                                                                                                                                                                                            v2_244.append(v1_187);
                                                                                                                                                                                                                            return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_244.toString());
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                        int v2_246 = new StringBuilder();
                                                                                                                                                                                                                        v2_246.append("new_phrasery_material_table(com.yunke.repository.db.table.NewPhraseryMaterialModel).\n Expected:\n");
                                                                                                                                                                                                                        v2_246.append(v4_229);
                                                                                                                                                                                                                        v2_246.append("\n Found:\n");
                                                                                                                                                                                                                        v2_246.append(v1_183);
                                                                                                                                                                                                                        return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_246.toString());
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                    int v2_248 = new StringBuilder();
                                                                                                                                                                                                                    v2_248.append("tiktok_reply_comment_history_table(com.yunke.repository.db.table.TiktokReplyCommentHistoryModel).\n Expected:\n");
                                                                                                                                                                                                                    v2_248.append(v4_224);
                                                                                                                                                                                                                    v2_248.append("\n Found:\n");
                                                                                                                                                                                                                    v2_248.append(v1_179);
                                                                                                                                                                                                                    return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_248.toString());
                                                                                                                                                                                                                }
                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                int v2_250 = new StringBuilder();
                                                                                                                                                                                                                v2_250.append("task_windows_table(com.yunke.repository.db.table.TaskWindowsModel).\n Expected:\n");
                                                                                                                                                                                                                v2_250.append(v4_219);
                                                                                                                                                                                                                v2_250.append("\n Found:\n");
                                                                                                                                                                                                                v2_250.append(v1_175);
                                                                                                                                                                                                                return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_250.toString());
                                                                                                                                                                                                            }
                                                                                                                                                                                                        } else {
                                                                                                                                                                                                            int v2_252 = new StringBuilder();
                                                                                                                                                                                                            v2_252.append("function_click_statistics_table(com.yunke.repository.db.table.FunctionClickStatisticsModel).\n Expected:\n");
                                                                                                                                                                                                            v2_252.append(v10_136);
                                                                                                                                                                                                            v2_252.append("\n Found:\n");
                                                                                                                                                                                                            v2_252.append(v1_171);
                                                                                                                                                                                                            return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_252.toString());
                                                                                                                                                                                                        }
                                                                                                                                                                                                    } else {
                                                                                                                                                                                                        int v2_254 = new StringBuilder();
                                                                                                                                                                                                        v2_254.append("crash_log_upload_tab(com.yunke.repository.db.table.CrashLogUploadModel).\n Expected:\n");
                                                                                                                                                                                                        v2_254.append(v10_134);
                                                                                                                                                                                                        v2_254.append("\n Found:\n");
                                                                                                                                                                                                        v2_254.append(v1_166);
                                                                                                                                                                                                        return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_254.toString());
                                                                                                                                                                                                    }
                                                                                                                                                                                                } else {
                                                                                                                                                                                                    int v2_256 = new StringBuilder();
                                                                                                                                                                                                    v2_256.append("notification_message_pending_reply_table(com.yunke.repository.db.table.NotificationMessagePendingReplyModel).\n Expected:\n");
                                                                                                                                                                                                    v2_256.append(v10_128);
                                                                                                                                                                                                    v2_256.append("\n Found:\n");
                                                                                                                                                                                                    v2_256.append(v1_159);
                                                                                                                                                                                                    return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_256.toString());
                                                                                                                                                                                                }
                                                                                                                                                                                            } else {
                                                                                                                                                                                                int v2_258 = new StringBuilder();
                                                                                                                                                                                                v2_258.append("notification_message_table(com.yunke.repository.db.table.NotificationMessageModel).\n Expected:\n");
                                                                                                                                                                                                v2_258.append(v10_122);
                                                                                                                                                                                                v2_258.append("\n Found:\n");
                                                                                                                                                                                                v2_258.append(v1_155);
                                                                                                                                                                                                return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_258.toString());
                                                                                                                                                                                            }
                                                                                                                                                                                        } else {
                                                                                                                                                                                            int v2_260 = new StringBuilder();
                                                                                                                                                                                            v2_260.append("xhs_video_comment_message_reply_table(com.yunke.repository.db.table.XhsVideoCommentMessageReplyModel).\n Expected:\n");
                                                                                                                                                                                            v2_260.append(v4_163);
                                                                                                                                                                                            v2_260.append("\n Found:\n");
                                                                                                                                                                                            v2_260.append(v1_151);
                                                                                                                                                                                            return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_260.toString());
                                                                                                                                                                                        }
                                                                                                                                                                                    } else {
                                                                                                                                                                                        int v2_262 = new StringBuilder();
                                                                                                                                                                                        v2_262.append("xhs_video_comment_aggregate_chat_table(com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel).\n Expected:\n");
                                                                                                                                                                                        v2_262.append(v6_231);
                                                                                                                                                                                        v2_262.append("\n Found:\n");
                                                                                                                                                                                        v2_262.append(v1_147);
                                                                                                                                                                                        return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_262.toString());
                                                                                                                                                                                    }
                                                                                                                                                                                } else {
                                                                                                                                                                                    int v2_264 = new StringBuilder();
                                                                                                                                                                                    v2_264.append("tiktok_video_comment_aggregate_chat_table(com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel).\n Expected:\n");
                                                                                                                                                                                    v2_264.append(v4_126);
                                                                                                                                                                                    v2_264.append("\n Found:\n");
                                                                                                                                                                                    v2_264.append(v1_139);
                                                                                                                                                                                    return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_264.toString());
                                                                                                                                                                                }
                                                                                                                                                                            } else {
                                                                                                                                                                                int v2_266 = new StringBuilder();
                                                                                                                                                                                v2_266.append("tiktok_video_comment_message_reply_table(com.yunke.repository.db.table.TiktokVideoCommentMessageReplyModel).\n Expected:\n");
                                                                                                                                                                                v2_266.append(v11_121);
                                                                                                                                                                                v2_266.append("\n Found:\n");
                                                                                                                                                                                v2_266.append(v1_135);
                                                                                                                                                                                return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_266.toString());
                                                                                                                                                                            }
                                                                                                                                                                        } else {
                                                                                                                                                                            int v2_268 = new StringBuilder();
                                                                                                                                                                            v2_268.append("ai_analysis_history_chats_table(com.yunke.repository.db.table.AiAnalysisHistoryChatsModel).\n Expected:\n");
                                                                                                                                                                            v2_268.append(v3_91);
                                                                                                                                                                            v2_268.append("\n Found:\n");
                                                                                                                                                                            v2_268.append(v1_131);
                                                                                                                                                                            return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_268.toString());
                                                                                                                                                                        }
                                                                                                                                                                    } else {
                                                                                                                                                                        int v2_270 = new StringBuilder();
                                                                                                                                                                        v2_270.append("wechat_room_msg_all(com.yunke.repository.db.table.WechatRoomMsgModel).\n Expected:\n");
                                                                                                                                                                        v2_270.append(v11_103);
                                                                                                                                                                        v2_270.append("\n Found:\n");
                                                                                                                                                                        v2_270.append(v1_127);
                                                                                                                                                                        return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_270.toString());
                                                                                                                                                                    }
                                                                                                                                                                } else {
                                                                                                                                                                    int v2_272 = new StringBuilder();
                                                                                                                                                                    v2_272.append("wechat_video_comment_aggregate_chat_table(com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel).\n Expected:\n");
                                                                                                                                                                    v2_272.append(v3_63);
                                                                                                                                                                    v2_272.append("\n Found:\n");
                                                                                                                                                                    v2_272.append(v1_123);
                                                                                                                                                                    return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_272.toString());
                                                                                                                                                                }
                                                                                                                                                            } else {
                                                                                                                                                                int v2_274 = new StringBuilder();
                                                                                                                                                                v2_274.append("wechat_video_comment_message_reply_table(com.yunke.repository.db.table.WechatVideoCommentMessageReplyModel).\n Expected:\n");
                                                                                                                                                                v2_274.append(v11_79);
                                                                                                                                                                v2_274.append("\n Found:\n");
                                                                                                                                                                v2_274.append(v1_119);
                                                                                                                                                                return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_274.toString());
                                                                                                                                                            }
                                                                                                                                                        } else {
                                                                                                                                                            String v3_163 = new StringBuilder();
                                                                                                                                                            v3_163.append("message_reply_table(com.yunke.repository.db.table.MessageReplyModel).\n Expected:\n");
                                                                                                                                                            v3_163.append(v2_59);
                                                                                                                                                            v3_163.append("\n Found:\n");
                                                                                                                                                            v3_163.append(v1_115);
                                                                                                                                                            return new androidx.room.RoomOpenHelper$ValidationResult(0, v3_163.toString());
                                                                                                                                                        }
                                                                                                                                                    } else {
                                                                                                                                                        int v2_276 = new StringBuilder();
                                                                                                                                                        v2_276.append("rpa_function_table(com.yunke.repository.db.table.RpaFunctionModel).\n Expected:\n");
                                                                                                                                                        v2_276.append(v9_117);
                                                                                                                                                        v2_276.append("\n Found:\n");
                                                                                                                                                        v2_276.append(v1_111);
                                                                                                                                                        return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_276.toString());
                                                                                                                                                    }
                                                                                                                                                } else {
                                                                                                                                                    int v2_278 = new StringBuilder();
                                                                                                                                                    v2_278.append("daily_execution_frequency_table(com.yunke.repository.db.table.DailyExecutionFrequencyModel).\n Expected:\n");
                                                                                                                                                    v2_278.append(v9_115);
                                                                                                                                                    v2_278.append("\n Found:\n");
                                                                                                                                                    v2_278.append(v1_107);
                                                                                                                                                    return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_278.toString());
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                                int v2_280 = new StringBuilder();
                                                                                                                                                v2_280.append("functional_frequency_table(com.yunke.repository.db.table.FunctionalFrequencyModel).\n Expected:\n");
                                                                                                                                                v2_280.append(v9_113);
                                                                                                                                                v2_280.append("\n Found:\n");
                                                                                                                                                v2_280.append(v1_103);
                                                                                                                                                return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_280.toString());
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            int v2_282 = new StringBuilder();
                                                                                                                                            v2_282.append("gpt_chat_history_table(com.yunke.repository.db.table.GptChatHistoryModel).\n Expected:\n");
                                                                                                                                            v2_282.append(v9_109);
                                                                                                                                            v2_282.append("\n Found:\n");
                                                                                                                                            v2_282.append(v1_99);
                                                                                                                                            return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_282.toString());
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        int v2_284 = new StringBuilder();
                                                                                                                                        v2_284.append("aggregate_chat_table(com.yunke.repository.db.table.AggregateChatModel).\n Expected:\n");
                                                                                                                                        v2_284.append(v6_164);
                                                                                                                                        v2_284.append("\n Found:\n");
                                                                                                                                        v2_284.append(v1_95);
                                                                                                                                        return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_284.toString());
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    int v2_286 = new StringBuilder();
                                                                                                                                    v2_286.append("open_more_hosting_setting_model(com.yunke.repository.db.table.OpenMoreHostingSettingModel).\n Expected:\n");
                                                                                                                                    v2_286.append(v9_87);
                                                                                                                                    v2_286.append("\n Found:\n");
                                                                                                                                    v2_286.append(v1_90);
                                                                                                                                    return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_286.toString());
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                int v2_288 = new StringBuilder();
                                                                                                                                v2_288.append("app_instance_model(com.yunke.repository.db.table.AppInstanceModel).\n Expected:\n");
                                                                                                                                v2_288.append(v4_8);
                                                                                                                                v2_288.append("\n Found:\n");
                                                                                                                                v2_288.append(v1_86);
                                                                                                                                return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_288.toString());
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            int v2_290 = new StringBuilder();
                                                                                                                            v2_290.append("pending_tasks_table(com.yunke.repository.db.table.PendingTasksModel).\n Expected:\n");
                                                                                                                            v2_290.append(v14_62);
                                                                                                                            v2_290.append("\n Found:\n");
                                                                                                                            v2_290.append(v1_82);
                                                                                                                            return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_290.toString());
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        int v2_292 = new StringBuilder();
                                                                                                                        v2_292.append("xiao_hong_shu_avatar_table(com.yunke.repository.db.table.XHSAvatarModel).\n Expected:\n");
                                                                                                                        v2_292.append(v12_20);
                                                                                                                        v2_292.append("\n Found:\n");
                                                                                                                        v2_292.append(v1_78);
                                                                                                                        return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_292.toString());
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    int v2_294 = new StringBuilder();
                                                                                                                    v2_294.append("toker_tiktok_label_history_table(com.yunke.repository.db.table.TokerTiktokLabelModel).\n Expected:\n");
                                                                                                                    v2_294.append(v12_18);
                                                                                                                    v2_294.append("\n Found:\n");
                                                                                                                    v2_294.append(v1_74);
                                                                                                                    return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_294.toString());
                                                                                                                }
                                                                                                            } else {
                                                                                                                int v2_296 = new StringBuilder();
                                                                                                                v2_296.append("toker_tiktok_send_private_history_table(com.yunke.repository.db.table.TokerTiktokSendPrivateHistoryModel).\n Expected:\n");
                                                                                                                v2_296.append(v6_95);
                                                                                                                v2_296.append("\n Found:\n");
                                                                                                                v2_296.append(v1_70);
                                                                                                                return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_296.toString());
                                                                                                            }
                                                                                                        } else {
                                                                                                            int v2_298 = new StringBuilder();
                                                                                                            v2_298.append("toker_tiktok_locality_look_history_table(com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel).\n Expected:\n");
                                                                                                            v2_298.append(v6_92);
                                                                                                            v2_298.append("\n Found:\n");
                                                                                                            v2_298.append(v1_66);
                                                                                                            return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_298.toString());
                                                                                                        }
                                                                                                    } else {
                                                                                                        int v2_300 = new StringBuilder();
                                                                                                        v2_300.append("toker_tiktok_avatar_table(com.yunke.repository.db.table.TokerTiktokAvatarModel).\n Expected:\n");
                                                                                                        v2_300.append(v6_90);
                                                                                                        v2_300.append("\n Found:\n");
                                                                                                        v2_300.append(v1_62);
                                                                                                        return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_300.toString());
                                                                                                    }
                                                                                                } else {
                                                                                                    int v2_302 = new StringBuilder();
                                                                                                    v2_302.append("script_library_content(com.yunke.repository.db.table.ScriptLibraryContentModel).\n Expected:\n");
                                                                                                    v2_302.append(v6_88);
                                                                                                    v2_302.append("\n Found:\n");
                                                                                                    v2_302.append(v1_58);
                                                                                                    return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_302.toString());
                                                                                                }
                                                                                            } else {
                                                                                                String v3_179 = new StringBuilder();
                                                                                                v3_179.append("script_library_keys(com.yunke.repository.db.table.ScriptLibraryKeysModel).\n Expected:\n");
                                                                                                v3_179.append(v2_6);
                                                                                                v3_179.append("\n Found:\n");
                                                                                                v3_179.append(v1_54);
                                                                                                return new androidx.room.RoomOpenHelper$ValidationResult(0, v3_179.toString());
                                                                                            }
                                                                                        } else {
                                                                                            int v2_304 = new StringBuilder();
                                                                                            v2_304.append("script_library_group(com.yunke.repository.db.table.ScriptLibraryGroupModel).\n Expected:\n");
                                                                                            v2_304.append(v14_39);
                                                                                            v2_304.append("\n Found:\n");
                                                                                            v2_304.append(v1_50);
                                                                                            return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_304.toString());
                                                                                        }
                                                                                    } else {
                                                                                        int v2_306 = new StringBuilder();
                                                                                        v2_306.append("msg_keyword_model(com.yunke.repository.db.table.MsgKeywordModel).\n Expected:\n");
                                                                                        v2_306.append(v10_52);
                                                                                        v2_306.append("\n Found:\n");
                                                                                        v2_306.append(v1_46);
                                                                                        return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_306.toString());
                                                                                    }
                                                                                } else {
                                                                                    int v2_308 = new StringBuilder();
                                                                                    v2_308.append("ai_sns_interaction_model(com.yunke.repository.db.table.AiSnsInteractionModel).\n Expected:\n");
                                                                                    v2_308.append(v6_58);
                                                                                    v2_308.append("\n Found:\n");
                                                                                    v2_308.append(v1_42);
                                                                                    return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_308.toString());
                                                                                }
                                                                            } else {
                                                                                int v2_310 = new StringBuilder();
                                                                                v2_310.append("auto_reply_keys_table(com.yunke.repository.db.table.AutoReplyKeysModel).\n Expected:\n");
                                                                                v2_310.append(v9_27);
                                                                                v2_310.append("\n Found:\n");
                                                                                v2_310.append(v1_38);
                                                                                return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_310.toString());
                                                                            }
                                                                        } else {
                                                                            int v2_312 = new StringBuilder();
                                                                            v2_312.append("task_queue_table(com.yunke.repository.db.table.TaskQueueModel).\n Expected:\n");
                                                                            v2_312.append(v14_27);
                                                                            v2_312.append("\n Found:\n");
                                                                            v2_312.append(v1_32);
                                                                            return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_312.toString());
                                                                        }
                                                                    } else {
                                                                        int v2_314 = new StringBuilder();
                                                                        v2_314.append("auto_send_friends_table(com.yunke.repository.db.table.AutoSendFriendsModel).\n Expected:\n");
                                                                        v2_314.append(v14_24);
                                                                        v2_314.append("\n Found:\n");
                                                                        v2_314.append(v1_26);
                                                                        return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_314.toString());
                                                                    }
                                                                } else {
                                                                    int v2_316 = new StringBuilder();
                                                                    v2_316.append("auto_reply_message_table(com.yunke.repository.db.table.AutoReplyMessageModel).\n Expected:\n");
                                                                    v2_316.append(v14_21);
                                                                    v2_316.append("\n Found:\n");
                                                                    v2_316.append(v1_22);
                                                                    return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_316.toString());
                                                                }
                                                            } else {
                                                                int v2_318 = new StringBuilder();
                                                                v2_318.append("auto_reply_keywords_table(com.yunke.repository.db.table.AutoReplyKeywordsModel).\n Expected:\n");
                                                                v2_318.append(v14_18);
                                                                v2_318.append("\n Found:\n");
                                                                v2_318.append(v1_18);
                                                                return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_318.toString());
                                                            }
                                                        } else {
                                                            int v2_320 = new StringBuilder();
                                                            v2_320.append("auto_reply_group_table(com.yunke.repository.db.table.AutoReplyGroupModel).\n Expected:\n");
                                                            v2_320.append(v15_5);
                                                            v2_320.append("\n Found:\n");
                                                            v2_320.append(v1_14);
                                                            return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_320.toString());
                                                        }
                                                    } else {
                                                        int v2_323 = new StringBuilder();
                                                        v2_323.append("wxz_config_table(com.yunke.repository.db.table.WxzConfigModel).\n Expected:\n");
                                                        v2_323.append(v14_5);
                                                        v2_323.append("\n Found:\n");
                                                        v2_323.append(v1_10);
                                                        return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_323.toString());
                                                    }
                                                } else {
                                                    int v2_325 = new StringBuilder();
                                                    v2_325.append("chat_gpt_table(com.yunke.repository.db.table.ChatGptModel).\n Expected:\n");
                                                    v2_325.append(v15_2);
                                                    v2_325.append("\n Found:\n");
                                                    v2_325.append(v1_6);
                                                    return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_325.toString());
                                                }
                                            } else {
                                                int v2_327 = new StringBuilder();
                                                v2_327.append("phone_address_book_table(com.yunke.repository.db.table.PhoneAddressBookModel).\n Expected:\n");
                                                v2_327.append(v14_1);
                                                v2_327.append("\n Found:\n");
                                                v2_327.append(v1_2);
                                                return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_327.toString());
                                            }
                                        } else {
                                            int v2_329 = new StringBuilder();
                                            v2_329.append("input_add_person_tab(com.yunke.repository.db.table.InputAddPersonModel).\n Expected:\n");
                                            v2_329.append(v13_101);
                                            v2_329.append("\n Found:\n");
                                            v2_329.append(v1_269);
                                            return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_329.toString());
                                        }
                                    } else {
                                        int v2_331 = new StringBuilder();
                                        v2_331.append("task_timeout_retry_table(com.yunke.repository.db.table.TaskTimeoutRetryModel).\n Expected:\n");
                                        v2_331.append(v13_99);
                                        v2_331.append("\n Found:\n");
                                        v2_331.append(v1_265);
                                        return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_331.toString());
                                    }
                                } else {
                                    int v2_333 = new StringBuilder();
                                    v2_333.append("task_result_table(com.yunke.repository.db.table.AssociateFriendsModel).\n Expected:\n");
                                    v2_333.append(v13_97);
                                    v2_333.append("\n Found:\n");
                                    v2_333.append(v1_261);
                                    return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_333.toString());
                                }
                            } else {
                                int v2_335 = new StringBuilder();
                                v2_335.append("task_tiktok_add_friends_table(com.yunke.repository.db.table.TaskTiktokAddFriendsModel).\n Expected:\n");
                                v2_335.append(v11_235);
                                v2_335.append("\n Found:\n");
                                v2_335.append(v1_257);
                                return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_335.toString());
                            }
                        } else {
                            int v2_337 = new StringBuilder();
                            v2_337.append("Wechat_friend_operation_record_table(com.yunke.repository.db.table.WechatFriendOperationRecordModel).\n Expected:\n");
                            v2_337.append(v9_177);
                            v2_337.append("\n Found:\n");
                            v2_337.append(v1_253);
                            return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_337.toString());
                        }
                    } else {
                        int v2_339 = new StringBuilder();
                        v2_339.append("address_book_friend_table(com.yunke.repository.db.table.AddressBookFriendModel).\n Expected:\n");
                        v2_339.append(v13_84);
                        v2_339.append("\n Found:\n");
                        v2_339.append(v1_204);
                        return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_339.toString());
                    }
                } else {
                    int v2_341 = new StringBuilder();
                    v2_341.append("wechat_friend_label_table(com.yunke.repository.db.table.WechatFriendLabelModel).\n Expected:\n");
                    v2_341.append(v12_182);
                    v2_341.append("\n Found:\n");
                    v2_341.append(v1_163);
                    return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_341.toString());
                }
            } else {
                int v2_343 = new StringBuilder();
                v2_343.append("wechat_friend_information_table(com.yunke.repository.db.table.WechatFriendInformationModel).\n Expected:\n");
                v2_343.append(v12_141);
                v2_343.append("\n Found:\n");
                v2_343.append(v1_143);
                return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_343.toString());
            }
        } else {
            int v2_345 = new StringBuilder();
            v2_345.append("task_add_friend_table(com.yunke.repository.db.table.TaskAddFriendModel).\n Expected:\n");
            v2_345.append(v8_5);
            v2_345.append("\n Found:\n");
            v2_345.append(v1_30);
            return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_345.toString());
        }
    }
}
