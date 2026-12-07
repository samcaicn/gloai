package com.yunke.repository.db;
public final class AppDB_Impl extends com.yunke.repository.db.AppDB {
    private volatile com.yunke.repository.db.dao.AddressBookFriendDao _addressBookFriendDao;
    private volatile com.yunke.repository.db.dao.AggregateChatDao _aggregateChatDao;
    private volatile com.yunke.repository.db.dao.AiAnalysisHistoryChatsDao _aiAnalysisHistoryChatsDao;
    private volatile com.yunke.repository.db.dao.AiSnsInteractionDao _aiSnsInteractionDao;
    private volatile com.yunke.repository.db.dao.AppInstanceDao _appInstanceDao;
    private volatile com.yunke.repository.db.dao.AssociateFriendsDao _associateFriendsDao;
    private volatile com.yunke.repository.db.dao.AutoReplyGroupDao _autoReplyGroupDao;
    private volatile com.yunke.repository.db.dao.AutoReplyKeysDao _autoReplyKeysDao;
    private volatile com.yunke.repository.db.dao.AutoReplyMessageDao _autoReplyMessageDao;
    private volatile com.yunke.repository.db.dao.AutoSendFriendsDao _autoSendFriendsDao;
    private volatile com.yunke.repository.db.dao.ChatGptDao _chatGptDao;
    private volatile com.yunke.repository.db.dao.CrashLogUploadDao _crashLogUploadDao;
    private volatile com.yunke.repository.db.dao.DailyExecutionFrequencyDao _dailyExecutionFrequencyDao;
    private volatile com.yunke.repository.db.dao.FunctionClickStatisticsDao _functionClickStatisticsDao;
    private volatile com.yunke.repository.db.dao.FunctionalFrequencyDao _functionalFrequencyDao;
    private volatile com.yunke.repository.db.dao.GptChatHistoryDao _gptChatHistoryDao;
    private volatile com.yunke.repository.db.dao.InputAddPersonDao _inputAddPersonDao;
    private volatile com.yunke.repository.db.dao.MessageReplyDao _messageReplyDao;
    private volatile com.yunke.repository.db.dao.MsgKeywordDao _msgKeywordDao;
    private volatile com.yunke.repository.db.dao.NewPhraseryDao _newPhraseryDao;
    private volatile com.yunke.repository.db.dao.NotificationMessageDao _notificationMessageDao;
    private volatile com.yunke.repository.db.dao.NotificationMessagePendingReplyDao _notificationMessagePendingReplyDao;
    private volatile com.yunke.repository.db.dao.OpenMoreHostingSettingDao _openMoreHostingSettingDao;
    private volatile com.yunke.repository.db.dao.PendingTasksDao _pendingTasksDao;
    private volatile com.yunke.repository.db.dao.PhoneAddressBookDao _phoneAddressBookDao;
    private volatile com.yunke.repository.db.dao.RpaFunctionDao _rpaFunctionDao;
    private volatile com.yunke.repository.db.dao.ScriptLibraryDao _scriptLibraryDao;
    private volatile com.yunke.repository.db.dao.TaskAddFriendDao _taskAddFriendDao;
    private volatile com.yunke.repository.db.dao.TaskQueueDao _taskQueueDao;
    private volatile com.yunke.repository.db.dao.TaskTiktokAddFriendsDao _taskTiktokAddFriendsDao;
    private volatile com.yunke.repository.db.dao.TaskTimeoutRetryDao _taskTimeoutRetryDao;
    private volatile com.yunke.repository.db.dao.TaskWindowsDao _taskWindowsDao;
    private volatile com.yunke.repository.db.dao.TiktokReplyCommentHistoryDao _tiktokReplyCommentHistoryDao;
    private volatile com.yunke.repository.db.dao.TiktokVideoCommentAggregateChatDao _tiktokVideoCommentAggregateChatDao;
    private volatile com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao _tiktokVideoCommentMessageReplyDao;
    private volatile com.yunke.repository.db.dao.TokerTiktokAvatarDao _tokerTiktokAvatarDao;
    private volatile com.yunke.repository.db.dao.TokerTiktokLabelHistoryDao _tokerTiktokLabelHistoryDao;
    private volatile com.yunke.repository.db.dao.TokerTiktokLocalityLookHistoryDao _tokerTiktokLocalityLookHistoryDao;
    private volatile com.yunke.repository.db.dao.TokerTiktokSendPrivateHistoryDao _tokerTiktokSendPrivateHistoryDao;
    private volatile com.yunke.repository.db.dao.WechatFriendInformationDao _wechatFriendInformationDao;
    private volatile com.yunke.repository.db.dao.WechatFriendLabelDao _wechatFriendLabelDao;
    private volatile com.yunke.repository.db.dao.WechatFriendOperationRecordDao _wechatFriendOperationRecordDao;
    private volatile com.yunke.repository.db.dao.WechatRoomMsgDao _wechatRoomMsgDao;
    private volatile com.yunke.repository.db.dao.WechatVideoCommentAggregateChatDao _wechatVideoCommentAggregateChatDao;
    private volatile com.yunke.repository.db.dao.WechatVideoCommentMessageReplyDao _wechatVideoCommentMessageReplyDao;
    private volatile com.yunke.repository.db.dao.WxzConfigDao _wxzConfigDao;
    private volatile com.yunke.repository.db.dao.XHSAvatarDao _xHSAvatarDao;
    private volatile com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao _xhsVideoCommentAggregateChatDao;
    private volatile com.yunke.repository.db.dao.XhsVideoCommentMessageReplyDao _xhsVideoCommentMessageReplyDao;

    public AppDB_Impl()
    {
        return;
    }

    static synthetic java.util.List access$000(com.yunke.repository.db.AppDB_Impl p0)
    {
        return p0.mCallbacks;
    }

    static synthetic java.util.List access$100(com.yunke.repository.db.AppDB_Impl p0)
    {
        return p0.mCallbacks;
    }

    static synthetic java.util.List access$1000(com.yunke.repository.db.AppDB_Impl p0)
    {
        return p0.mCallbacks;
    }

    static synthetic java.util.List access$200(com.yunke.repository.db.AppDB_Impl p0)
    {
        return p0.mCallbacks;
    }

    static synthetic java.util.List access$300(com.yunke.repository.db.AppDB_Impl p0)
    {
        return p0.mCallbacks;
    }

    static synthetic java.util.List access$400(com.yunke.repository.db.AppDB_Impl p0)
    {
        return p0.mCallbacks;
    }

    static synthetic java.util.List access$500(com.yunke.repository.db.AppDB_Impl p0)
    {
        return p0.mCallbacks;
    }

    static synthetic androidx.sqlite.db.SupportSQLiteDatabase access$602(com.yunke.repository.db.AppDB_Impl p0, androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p0.mDatabase = p1;
        return p1;
    }

    static synthetic void access$700(com.yunke.repository.db.AppDB_Impl p0, androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p0.internalInitInvalidationTracker(p1);
        return;
    }

    static synthetic java.util.List access$800(com.yunke.repository.db.AppDB_Impl p0)
    {
        return p0.mCallbacks;
    }

    static synthetic java.util.List access$900(com.yunke.repository.db.AppDB_Impl p0)
    {
        return p0.mCallbacks;
    }

    public void clearAllTables()
    {
        super.assertNotMainThread();
        androidx.sqlite.db.SupportSQLiteDatabase v2_1 = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            v2_1.execSQL("PRAGMA defer_foreign_keys = TRUE");
            v2_1.execSQL("DELETE FROM `task_add_friend_table`");
            v2_1.execSQL("DELETE FROM `wechat_friend_information_table`");
            v2_1.execSQL("DELETE FROM `wechat_friend_label_table`");
            v2_1.execSQL("DELETE FROM `address_book_friend_table`");
            v2_1.execSQL("DELETE FROM `Wechat_friend_operation_record_table`");
            v2_1.execSQL("DELETE FROM `task_tiktok_add_friends_table`");
            v2_1.execSQL("DELETE FROM `task_result_table`");
            v2_1.execSQL("DELETE FROM `task_timeout_retry_table`");
            v2_1.execSQL("DELETE FROM `input_add_person_tab`");
            v2_1.execSQL("DELETE FROM `phone_address_book_table`");
            v2_1.execSQL("DELETE FROM `chat_gpt_table`");
            v2_1.execSQL("DELETE FROM `wxz_config_table`");
            v2_1.execSQL("DELETE FROM `auto_reply_group_table`");
            v2_1.execSQL("DELETE FROM `auto_reply_keywords_table`");
            v2_1.execSQL("DELETE FROM `auto_reply_message_table`");
            v2_1.execSQL("DELETE FROM `auto_send_friends_table`");
            v2_1.execSQL("DELETE FROM `task_queue_table`");
            v2_1.execSQL("DELETE FROM `auto_reply_keys_table`");
            v2_1.execSQL("DELETE FROM `ai_sns_interaction_model`");
            v2_1.execSQL("DELETE FROM `msg_keyword_model`");
            v2_1.execSQL("DELETE FROM `script_library_group`");
            v2_1.execSQL("DELETE FROM `script_library_keys`");
            v2_1.execSQL("DELETE FROM `script_library_content`");
            v2_1.execSQL("DELETE FROM `toker_tiktok_avatar_table`");
            v2_1.execSQL("DELETE FROM `toker_tiktok_locality_look_history_table`");
            v2_1.execSQL("DELETE FROM `toker_tiktok_send_private_history_table`");
            v2_1.execSQL("DELETE FROM `toker_tiktok_label_history_table`");
            v2_1.execSQL("DELETE FROM `xiao_hong_shu_avatar_table`");
            v2_1.execSQL("DELETE FROM `pending_tasks_table`");
            v2_1.execSQL("DELETE FROM `app_instance_model`");
            v2_1.execSQL("DELETE FROM `open_more_hosting_setting_model`");
            v2_1.execSQL("DELETE FROM `aggregate_chat_table`");
            v2_1.execSQL("DELETE FROM `gpt_chat_history_table`");
            v2_1.execSQL("DELETE FROM `functional_frequency_table`");
            v2_1.execSQL("DELETE FROM `daily_execution_frequency_table`");
            v2_1.execSQL("DELETE FROM `rpa_function_table`");
            v2_1.execSQL("DELETE FROM `message_reply_table`");
            v2_1.execSQL("DELETE FROM `wechat_video_comment_message_reply_table`");
            v2_1.execSQL("DELETE FROM `wechat_video_comment_aggregate_chat_table`");
            v2_1.execSQL("DELETE FROM `wechat_room_msg_all`");
            v2_1.execSQL("DELETE FROM `ai_analysis_history_chats_table`");
            v2_1.execSQL("DELETE FROM `tiktok_video_comment_message_reply_table`");
            v2_1.execSQL("DELETE FROM `tiktok_video_comment_aggregate_chat_table`");
            v2_1.execSQL("DELETE FROM `xhs_video_comment_aggregate_chat_table`");
            v2_1.execSQL("DELETE FROM `xhs_video_comment_message_reply_table`");
            v2_1.execSQL("DELETE FROM `notification_message_table`");
            v2_1.execSQL("DELETE FROM `notification_message_pending_reply_table`");
            v2_1.execSQL("DELETE FROM `crash_log_upload_tab`");
            v2_1.execSQL("DELETE FROM `function_click_statistics_table`");
            v2_1.execSQL("DELETE FROM `task_windows_table`");
            v2_1.execSQL("DELETE FROM `tiktok_reply_comment_history_table`");
            v2_1.execSQL("DELETE FROM `new_phrasery_material_table`");
            v2_1.execSQL("DELETE FROM `new_phrasery_match_text_table`");
            v2_1.execSQL("DELETE FROM `new_phrasery_hit_log_table`");
            super.setTransactionSuccessful();
            super.endTransaction();
            v2_1.query("PRAGMA wal_checkpoint(FULL)").close();
            boolean v1_2 = v2_1.inTransaction();
        } catch (Throwable v3_11) {
            super.endTransaction();
            v2_1.query(v1_2).close();
            if (!v2_1.inTransaction()) {
                v2_1.execSQL("VACUUM");
            }
            throw v3_11;
        }
        if (!v1_2) {
            v2_1.execSQL("VACUUM");
        }
        return;
    }

    protected androidx.room.InvalidationTracker createInvalidationTracker()
    {
        String v5 = "wechat_friend_label_table";
        String v7 = "Wechat_friend_operation_record_table";
        String v9 = "task_result_table";
        String v11 = "input_add_person_tab";
        String v13 = "chat_gpt_table";
        String v15 = "auto_reply_group_table";
        String v17 = "auto_reply_message_table";
        String v19 = "task_queue_table";
        String v21 = "ai_sns_interaction_model";
        String v23 = "script_library_group";
        String v25 = "script_library_content";
        String v27 = "toker_tiktok_locality_look_history_table";
        String v29 = "toker_tiktok_label_history_table";
        String v31 = "pending_tasks_table";
        String v33 = "open_more_hosting_setting_model";
        String v35 = "gpt_chat_history_table";
        String v37 = "daily_execution_frequency_table";
        String v39 = "message_reply_table";
        String v41 = "wechat_video_comment_aggregate_chat_table";
        String v43 = "ai_analysis_history_chats_table";
        String v45 = "tiktok_video_comment_aggregate_chat_table";
        String v47 = "xhs_video_comment_message_reply_table";
        String v49 = "notification_message_pending_reply_table";
        String v51 = "function_click_statistics_table";
        String v53 = "tiktok_reply_comment_history_table";
        return new androidx.room.InvalidationTracker(this, new java.util.HashMap(0), new java.util.HashMap(0), new String[] {"task_add_friend_table", "new_phrasery_hit_log_table"}));
    }

    protected androidx.sqlite.db.SupportSQLiteOpenHelper createOpenHelper(androidx.room.DatabaseConfiguration p5)
    {
        return p5.sqliteOpenHelperFactory.create(androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration.builder(p5.context).name(p5.name).callback(new androidx.room.RoomOpenHelper(p5, new com.yunke.repository.db.AppDB_Impl$1(this, 49), "5e3995374a429e495fdc80fd23e12037", "9587ddbd52f6db5c0871646b02901931")).build());
    }

    public com.yunke.repository.db.dao.AddressBookFriendDao getAddressBookFriendDao()
    {
        if (this._addressBookFriendDao == null) {
            if (this._addressBookFriendDao == null) {
                this._addressBookFriendDao = new com.yunke.repository.db.dao.AddressBookFriendDao_Impl(this);
            }
            return this._addressBookFriendDao;
        } else {
            return this._addressBookFriendDao;
        }
    }

    public com.yunke.repository.db.dao.AggregateChatDao getAggregateChatDao()
    {
        if (this._aggregateChatDao == null) {
            if (this._aggregateChatDao == null) {
                this._aggregateChatDao = new com.yunke.repository.db.dao.AggregateChatDao_Impl(this);
            }
            return this._aggregateChatDao;
        } else {
            return this._aggregateChatDao;
        }
    }

    public com.yunke.repository.db.dao.AiAnalysisHistoryChatsDao getAiAnalysisHistoryChatsDao()
    {
        if (this._aiAnalysisHistoryChatsDao == null) {
            if (this._aiAnalysisHistoryChatsDao == null) {
                this._aiAnalysisHistoryChatsDao = new com.yunke.repository.db.dao.AiAnalysisHistoryChatsDao_Impl(this);
            }
            return this._aiAnalysisHistoryChatsDao;
        } else {
            return this._aiAnalysisHistoryChatsDao;
        }
    }

    public com.yunke.repository.db.dao.AiSnsInteractionDao getAiSnsInteractionDao()
    {
        if (this._aiSnsInteractionDao == null) {
            if (this._aiSnsInteractionDao == null) {
                this._aiSnsInteractionDao = new com.yunke.repository.db.dao.AiSnsInteractionDao_Impl(this);
            }
            return this._aiSnsInteractionDao;
        } else {
            return this._aiSnsInteractionDao;
        }
    }

    public com.yunke.repository.db.dao.TokerTiktokAvatarDao getAppAvatarDao()
    {
        if (this._tokerTiktokAvatarDao == null) {
            if (this._tokerTiktokAvatarDao == null) {
                this._tokerTiktokAvatarDao = new com.yunke.repository.db.dao.TokerTiktokAvatarDao_Impl(this);
            }
            return this._tokerTiktokAvatarDao;
        } else {
            return this._tokerTiktokAvatarDao;
        }
    }

    public com.yunke.repository.db.dao.AppInstanceDao getAppInstanceDao()
    {
        if (this._appInstanceDao == null) {
            if (this._appInstanceDao == null) {
                this._appInstanceDao = new com.yunke.repository.db.dao.AppInstanceDao_Impl(this);
            }
            return this._appInstanceDao;
        } else {
            return this._appInstanceDao;
        }
    }

    public com.yunke.repository.db.dao.AssociateFriendsDao getAssociateFriendsDao()
    {
        if (this._associateFriendsDao == null) {
            if (this._associateFriendsDao == null) {
                this._associateFriendsDao = new com.yunke.repository.db.dao.AssociateFriendsDao_Impl(this);
            }
            return this._associateFriendsDao;
        } else {
            return this._associateFriendsDao;
        }
    }

    public java.util.List getAutoMigrations(java.util.Map p39)
    {
        java.util.List v0_1 = new com.yunke.repository.db.AppDB_AutoMigration_11_12_Impl();
        int v1_26 = new com.yunke.repository.db.AppDB_AutoMigration_12_13_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_13_14_Impl v2_1 = new com.yunke.repository.db.AppDB_AutoMigration_13_14_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_14_15_Impl v3_1 = new com.yunke.repository.db.AppDB_AutoMigration_14_15_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_15_16_Impl v4_1 = new com.yunke.repository.db.AppDB_AutoMigration_15_16_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_16_17_Impl v5_1 = new com.yunke.repository.db.AppDB_AutoMigration_16_17_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_17_18_Impl v6_1 = new com.yunke.repository.db.AppDB_AutoMigration_17_18_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_18_19_Impl v7_1 = new com.yunke.repository.db.AppDB_AutoMigration_18_19_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_19_20_Impl v8_1 = new com.yunke.repository.db.AppDB_AutoMigration_19_20_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_20_21_Impl v9_1 = new com.yunke.repository.db.AppDB_AutoMigration_20_21_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_21_22_Impl v10_1 = new com.yunke.repository.db.AppDB_AutoMigration_21_22_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_22_23_Impl v11_1 = new com.yunke.repository.db.AppDB_AutoMigration_22_23_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_23_24_Impl v12_1 = new com.yunke.repository.db.AppDB_AutoMigration_23_24_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_24_25_Impl v13_1 = new com.yunke.repository.db.AppDB_AutoMigration_24_25_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_25_26_Impl v14_1 = new com.yunke.repository.db.AppDB_AutoMigration_25_26_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_26_27_Impl v15_1 = new com.yunke.repository.db.AppDB_AutoMigration_26_27_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_27_28_Impl v16_1 = new com.yunke.repository.db.AppDB_AutoMigration_27_28_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_28_29_Impl v17_1 = new com.yunke.repository.db.AppDB_AutoMigration_28_29_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_29_30_Impl v18_1 = new com.yunke.repository.db.AppDB_AutoMigration_29_30_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_30_31_Impl v19_1 = new com.yunke.repository.db.AppDB_AutoMigration_30_31_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_31_32_Impl v20_1 = new com.yunke.repository.db.AppDB_AutoMigration_31_32_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_32_33_Impl v21_1 = new com.yunke.repository.db.AppDB_AutoMigration_32_33_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_33_34_Impl v22_1 = new com.yunke.repository.db.AppDB_AutoMigration_33_34_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_34_35_Impl v23_1 = new com.yunke.repository.db.AppDB_AutoMigration_34_35_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_35_36_Impl v24_1 = new com.yunke.repository.db.AppDB_AutoMigration_35_36_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_36_37_Impl v25_1 = new com.yunke.repository.db.AppDB_AutoMigration_36_37_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_37_38_Impl v26_1 = new com.yunke.repository.db.AppDB_AutoMigration_37_38_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_38_39_Impl v27_1 = new com.yunke.repository.db.AppDB_AutoMigration_38_39_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_39_40_Impl v28_1 = new com.yunke.repository.db.AppDB_AutoMigration_39_40_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_40_41_Impl v29_1 = new com.yunke.repository.db.AppDB_AutoMigration_40_41_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_41_42_Impl v30_1 = new com.yunke.repository.db.AppDB_AutoMigration_41_42_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_42_43_Impl v31_1 = new com.yunke.repository.db.AppDB_AutoMigration_42_43_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_43_44_Impl v32_1 = new com.yunke.repository.db.AppDB_AutoMigration_43_44_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_44_45_Impl v33_1 = new com.yunke.repository.db.AppDB_AutoMigration_44_45_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_45_46_Impl v34_1 = new com.yunke.repository.db.AppDB_AutoMigration_45_46_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_46_47_Impl v35_1 = new com.yunke.repository.db.AppDB_AutoMigration_46_47_Impl();
        com.yunke.repository.db.AppDB_AutoMigration_47_48_Impl v36_1 = new com.yunke.repository.db.AppDB_AutoMigration_47_48_Impl();
        java.util.List v0_4 = new androidx.room.migration.Migration[37];
        v0_4[0] = v0_1;
        v0_4[1] = v1_26;
        v0_4[2] = v2_1;
        v0_4[3] = v3_1;
        v0_4[4] = v4_1;
        v0_4[5] = v5_1;
        v0_4[6] = v6_1;
        v0_4[7] = v7_1;
        v0_4[8] = v8_1;
        v0_4[9] = v9_1;
        v0_4[10] = v10_1;
        v0_4[11] = v11_1;
        v0_4[12] = v12_1;
        v0_4[13] = v13_1;
        v0_4[14] = v14_1;
        v0_4[15] = v15_1;
        v0_4[16] = v16_1;
        v0_4[17] = v17_1;
        v0_4[18] = v18_1;
        v0_4[19] = v19_1;
        v0_4[20] = v20_1;
        v0_4[21] = v21_1;
        v0_4[22] = v22_1;
        v0_4[23] = v23_1;
        v0_4[24] = v24_1;
        v0_4[25] = v25_1;
        v0_4[26] = v26_1;
        v0_4[27] = v27_1;
        v0_4[28] = v28_1;
        v0_4[29] = v29_1;
        v0_4[30] = v30_1;
        v0_4[31] = v31_1;
        v0_4[32] = v32_1;
        v0_4[33] = v33_1;
        v0_4[34] = v34_1;
        v0_4[35] = v35_1;
        v0_4[36] = v36_1;
        return java.util.Arrays.asList(v0_4);
    }

    public com.yunke.repository.db.dao.AutoReplyGroupDao getAutoReplyGroupDao()
    {
        if (this._autoReplyGroupDao == null) {
            if (this._autoReplyGroupDao == null) {
                this._autoReplyGroupDao = new com.yunke.repository.db.dao.AutoReplyGroupDao_Impl(this);
            }
            return this._autoReplyGroupDao;
        } else {
            return this._autoReplyGroupDao;
        }
    }

    public com.yunke.repository.db.dao.AutoReplyKeysDao getAutoReplyKeysDao()
    {
        if (this._autoReplyKeysDao == null) {
            if (this._autoReplyKeysDao == null) {
                this._autoReplyKeysDao = new com.yunke.repository.db.dao.AutoReplyKeysDao_Impl(this);
            }
            return this._autoReplyKeysDao;
        } else {
            return this._autoReplyKeysDao;
        }
    }

    public com.yunke.repository.db.dao.AutoReplyMessageDao getAutoReplyMessageDao()
    {
        if (this._autoReplyMessageDao == null) {
            if (this._autoReplyMessageDao == null) {
                this._autoReplyMessageDao = new com.yunke.repository.db.dao.AutoReplyMessageDao_Impl(this);
            }
            return this._autoReplyMessageDao;
        } else {
            return this._autoReplyMessageDao;
        }
    }

    public com.yunke.repository.db.dao.AutoSendFriendsDao getAutoSendFriendsDao()
    {
        if (this._autoSendFriendsDao == null) {
            if (this._autoSendFriendsDao == null) {
                this._autoSendFriendsDao = new com.yunke.repository.db.dao.AutoSendFriendsDao_Impl(this);
            }
            return this._autoSendFriendsDao;
        } else {
            return this._autoSendFriendsDao;
        }
    }

    public com.yunke.repository.db.dao.ChatGptDao getChatGptDao()
    {
        if (this._chatGptDao == null) {
            if (this._chatGptDao == null) {
                this._chatGptDao = new com.yunke.repository.db.dao.ChatGptDao_Impl(this);
            }
            return this._chatGptDao;
        } else {
            return this._chatGptDao;
        }
    }

    public com.yunke.repository.db.dao.CrashLogUploadDao getCrashLogUploadDao()
    {
        if (this._crashLogUploadDao == null) {
            if (this._crashLogUploadDao == null) {
                this._crashLogUploadDao = new com.yunke.repository.db.dao.CrashLogUploadDao_Impl(this);
            }
            return this._crashLogUploadDao;
        } else {
            return this._crashLogUploadDao;
        }
    }

    public com.yunke.repository.db.dao.DailyExecutionFrequencyDao getDailyExecutionFrequencyDao()
    {
        if (this._dailyExecutionFrequencyDao == null) {
            if (this._dailyExecutionFrequencyDao == null) {
                this._dailyExecutionFrequencyDao = new com.yunke.repository.db.dao.DailyExecutionFrequencyDao_Impl(this);
            }
            return this._dailyExecutionFrequencyDao;
        } else {
            return this._dailyExecutionFrequencyDao;
        }
    }

    public com.yunke.repository.db.dao.FunctionClickStatisticsDao getFunctionClickStatisticsDao()
    {
        if (this._functionClickStatisticsDao == null) {
            if (this._functionClickStatisticsDao == null) {
                this._functionClickStatisticsDao = new com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl(this);
            }
            return this._functionClickStatisticsDao;
        } else {
            return this._functionClickStatisticsDao;
        }
    }

    public com.yunke.repository.db.dao.FunctionalFrequencyDao getFunctionalFrequencyDao()
    {
        if (this._functionalFrequencyDao == null) {
            if (this._functionalFrequencyDao == null) {
                this._functionalFrequencyDao = new com.yunke.repository.db.dao.FunctionalFrequencyDao_Impl(this);
            }
            return this._functionalFrequencyDao;
        } else {
            return this._functionalFrequencyDao;
        }
    }

    public com.yunke.repository.db.dao.GptChatHistoryDao getGptChatHistoryDao()
    {
        if (this._gptChatHistoryDao == null) {
            if (this._gptChatHistoryDao == null) {
                this._gptChatHistoryDao = new com.yunke.repository.db.dao.GptChatHistoryDao_Impl(this);
            }
            return this._gptChatHistoryDao;
        } else {
            return this._gptChatHistoryDao;
        }
    }

    public com.yunke.repository.db.dao.InputAddPersonDao getInputAddDao()
    {
        if (this._inputAddPersonDao == null) {
            if (this._inputAddPersonDao == null) {
                this._inputAddPersonDao = new com.yunke.repository.db.dao.InputAddPersonDao_Impl(this);
            }
            return this._inputAddPersonDao;
        } else {
            return this._inputAddPersonDao;
        }
    }

    public com.yunke.repository.db.dao.MessageReplyDao getMessageReplyDao()
    {
        if (this._messageReplyDao == null) {
            if (this._messageReplyDao == null) {
                this._messageReplyDao = new com.yunke.repository.db.dao.MessageReplyDao_Impl(this);
            }
            return this._messageReplyDao;
        } else {
            return this._messageReplyDao;
        }
    }

    public com.yunke.repository.db.dao.MsgKeywordDao getMsgKeywordDao()
    {
        if (this._msgKeywordDao == null) {
            if (this._msgKeywordDao == null) {
                this._msgKeywordDao = new com.yunke.repository.db.dao.MsgKeywordDao_Impl(this);
            }
            return this._msgKeywordDao;
        } else {
            return this._msgKeywordDao;
        }
    }

    public com.yunke.repository.db.dao.NewPhraseryDao getNewPhraseryDao()
    {
        if (this._newPhraseryDao == null) {
            if (this._newPhraseryDao == null) {
                this._newPhraseryDao = new com.yunke.repository.db.dao.NewPhraseryDao_Impl(this);
            }
            return this._newPhraseryDao;
        } else {
            return this._newPhraseryDao;
        }
    }

    public com.yunke.repository.db.dao.NotificationMessageDao getNotificationMessageDao()
    {
        if (this._notificationMessageDao == null) {
            if (this._notificationMessageDao == null) {
                this._notificationMessageDao = new com.yunke.repository.db.dao.NotificationMessageDao_Impl(this);
            }
            return this._notificationMessageDao;
        } else {
            return this._notificationMessageDao;
        }
    }

    public com.yunke.repository.db.dao.NotificationMessagePendingReplyDao getNotificationMessagePendingReplyDao()
    {
        if (this._notificationMessagePendingReplyDao == null) {
            if (this._notificationMessagePendingReplyDao == null) {
                this._notificationMessagePendingReplyDao = new com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl(this);
            }
            return this._notificationMessagePendingReplyDao;
        } else {
            return this._notificationMessagePendingReplyDao;
        }
    }

    public com.yunke.repository.db.dao.OpenMoreHostingSettingDao getOpenMoreHostingSettingDao()
    {
        if (this._openMoreHostingSettingDao == null) {
            if (this._openMoreHostingSettingDao == null) {
                this._openMoreHostingSettingDao = new com.yunke.repository.db.dao.OpenMoreHostingSettingDao_Impl(this);
            }
            return this._openMoreHostingSettingDao;
        } else {
            return this._openMoreHostingSettingDao;
        }
    }

    public com.yunke.repository.db.dao.PendingTasksDao getPendingTasksDao()
    {
        if (this._pendingTasksDao == null) {
            if (this._pendingTasksDao == null) {
                this._pendingTasksDao = new com.yunke.repository.db.dao.PendingTasksDao_Impl(this);
            }
            return this._pendingTasksDao;
        } else {
            return this._pendingTasksDao;
        }
    }

    public com.yunke.repository.db.dao.PhoneAddressBookDao getPhoneAddressBookDao()
    {
        if (this._phoneAddressBookDao == null) {
            if (this._phoneAddressBookDao == null) {
                this._phoneAddressBookDao = new com.yunke.repository.db.dao.PhoneAddressBookDao_Impl(this);
            }
            return this._phoneAddressBookDao;
        } else {
            return this._phoneAddressBookDao;
        }
    }

    public java.util.Set getRequiredAutoMigrationSpecs()
    {
        return new java.util.HashSet();
    }

    protected java.util.Map getRequiredTypeConverters()
    {
        java.util.HashMap v0_1 = new java.util.HashMap();
        v0_1.put(com.yunke.repository.db.dao.TaskAddFriendDao, com.yunke.repository.db.dao.TaskAddFriendDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.TaskTiktokAddFriendsDao, com.yunke.repository.db.dao.TaskTiktokAddFriendsDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.WechatFriendInformationDao, com.yunke.repository.db.dao.WechatFriendInformationDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.WechatFriendLabelDao, com.yunke.repository.db.dao.WechatFriendLabelDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.WechatFriendOperationRecordDao, com.yunke.repository.db.dao.WechatFriendOperationRecordDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.AddressBookFriendDao, com.yunke.repository.db.dao.AddressBookFriendDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.AssociateFriendsDao, com.yunke.repository.db.dao.AssociateFriendsDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.TaskTimeoutRetryDao, com.yunke.repository.db.dao.TaskTimeoutRetryDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.InputAddPersonDao, com.yunke.repository.db.dao.InputAddPersonDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.PhoneAddressBookDao, com.yunke.repository.db.dao.PhoneAddressBookDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.ChatGptDao, com.yunke.repository.db.dao.ChatGptDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.WxzConfigDao, com.yunke.repository.db.dao.WxzConfigDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.AutoReplyGroupDao, com.yunke.repository.db.dao.AutoReplyGroupDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.AutoReplyMessageDao, com.yunke.repository.db.dao.AutoReplyMessageDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.AutoSendFriendsDao, com.yunke.repository.db.dao.AutoSendFriendsDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.TaskQueueDao, com.yunke.repository.db.dao.TaskQueueDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.AutoReplyKeysDao, com.yunke.repository.db.dao.AutoReplyKeysDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.MsgKeywordDao, com.yunke.repository.db.dao.MsgKeywordDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.AiSnsInteractionDao, com.yunke.repository.db.dao.AiSnsInteractionDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.ScriptLibraryDao, com.yunke.repository.db.dao.ScriptLibraryDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.TokerTiktokAvatarDao, com.yunke.repository.db.dao.TokerTiktokAvatarDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.TokerTiktokLocalityLookHistoryDao, com.yunke.repository.db.dao.TokerTiktokLocalityLookHistoryDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.TokerTiktokSendPrivateHistoryDao, com.yunke.repository.db.dao.TokerTiktokSendPrivateHistoryDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.TokerTiktokLabelHistoryDao, com.yunke.repository.db.dao.TokerTiktokLabelHistoryDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.XHSAvatarDao, com.yunke.repository.db.dao.XHSAvatarDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.PendingTasksDao, com.yunke.repository.db.dao.PendingTasksDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.AppInstanceDao, com.yunke.repository.db.dao.AppInstanceDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.OpenMoreHostingSettingDao, com.yunke.repository.db.dao.OpenMoreHostingSettingDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.FunctionalFrequencyDao, com.yunke.repository.db.dao.FunctionalFrequencyDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.DailyExecutionFrequencyDao, com.yunke.repository.db.dao.DailyExecutionFrequencyDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.AggregateChatDao, com.yunke.repository.db.dao.AggregateChatDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.GptChatHistoryDao, com.yunke.repository.db.dao.GptChatHistoryDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.RpaFunctionDao, com.yunke.repository.db.dao.RpaFunctionDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.MessageReplyDao, com.yunke.repository.db.dao.MessageReplyDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.WechatVideoCommentMessageReplyDao, com.yunke.repository.db.dao.WechatVideoCommentMessageReplyDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao, com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.WechatVideoCommentAggregateChatDao, com.yunke.repository.db.dao.WechatVideoCommentAggregateChatDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.TiktokVideoCommentAggregateChatDao, com.yunke.repository.db.dao.TiktokVideoCommentAggregateChatDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.WechatRoomMsgDao, com.yunke.repository.db.dao.WechatRoomMsgDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.AiAnalysisHistoryChatsDao, com.yunke.repository.db.dao.AiAnalysisHistoryChatsDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao, com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.XhsVideoCommentMessageReplyDao, com.yunke.repository.db.dao.XhsVideoCommentMessageReplyDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.NotificationMessageDao, com.yunke.repository.db.dao.NotificationMessageDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao, com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.CrashLogUploadDao, com.yunke.repository.db.dao.CrashLogUploadDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.FunctionClickStatisticsDao, com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.TaskWindowsDao, com.yunke.repository.db.dao.TaskWindowsDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.TiktokReplyCommentHistoryDao, com.yunke.repository.db.dao.TiktokReplyCommentHistoryDao_Impl.getRequiredConverters());
        v0_1.put(com.yunke.repository.db.dao.NewPhraseryDao, com.yunke.repository.db.dao.NewPhraseryDao_Impl.getRequiredConverters());
        return v0_1;
    }

    public com.yunke.repository.db.dao.RpaFunctionDao getRpaFunctionDao()
    {
        if (this._rpaFunctionDao == null) {
            if (this._rpaFunctionDao == null) {
                this._rpaFunctionDao = new com.yunke.repository.db.dao.RpaFunctionDao_Impl(this);
            }
            return this._rpaFunctionDao;
        } else {
            return this._rpaFunctionDao;
        }
    }

    public com.yunke.repository.db.dao.ScriptLibraryDao getScriptLibraryDao()
    {
        if (this._scriptLibraryDao == null) {
            if (this._scriptLibraryDao == null) {
                this._scriptLibraryDao = new com.yunke.repository.db.dao.ScriptLibraryDao_Impl(this);
            }
            return this._scriptLibraryDao;
        } else {
            return this._scriptLibraryDao;
        }
    }

    public com.yunke.repository.db.dao.TaskAddFriendDao getTaskAddFriendDao()
    {
        if (this._taskAddFriendDao == null) {
            if (this._taskAddFriendDao == null) {
                this._taskAddFriendDao = new com.yunke.repository.db.dao.TaskAddFriendDao_Impl(this);
            }
            return this._taskAddFriendDao;
        } else {
            return this._taskAddFriendDao;
        }
    }

    public com.yunke.repository.db.dao.TaskQueueDao getTaskQueueDao()
    {
        if (this._taskQueueDao == null) {
            if (this._taskQueueDao == null) {
                this._taskQueueDao = new com.yunke.repository.db.dao.TaskQueueDao_Impl(this);
            }
            return this._taskQueueDao;
        } else {
            return this._taskQueueDao;
        }
    }

    public com.yunke.repository.db.dao.TaskTiktokAddFriendsDao getTaskTiktokAddFriendsDao()
    {
        if (this._taskTiktokAddFriendsDao == null) {
            if (this._taskTiktokAddFriendsDao == null) {
                this._taskTiktokAddFriendsDao = new com.yunke.repository.db.dao.TaskTiktokAddFriendsDao_Impl(this);
            }
            return this._taskTiktokAddFriendsDao;
        } else {
            return this._taskTiktokAddFriendsDao;
        }
    }

    public com.yunke.repository.db.dao.TaskTimeoutRetryDao getTaskTimeoutRetryModel()
    {
        if (this._taskTimeoutRetryDao == null) {
            if (this._taskTimeoutRetryDao == null) {
                this._taskTimeoutRetryDao = new com.yunke.repository.db.dao.TaskTimeoutRetryDao_Impl(this);
            }
            return this._taskTimeoutRetryDao;
        } else {
            return this._taskTimeoutRetryDao;
        }
    }

    public com.yunke.repository.db.dao.TaskWindowsDao getTaskWindowsDao()
    {
        if (this._taskWindowsDao == null) {
            if (this._taskWindowsDao == null) {
                this._taskWindowsDao = new com.yunke.repository.db.dao.TaskWindowsDao_Impl(this);
            }
            return this._taskWindowsDao;
        } else {
            return this._taskWindowsDao;
        }
    }

    public com.yunke.repository.db.dao.TokerTiktokLocalityLookHistoryDao getTiktokLocalityLookHistoryDao()
    {
        if (this._tokerTiktokLocalityLookHistoryDao == null) {
            if (this._tokerTiktokLocalityLookHistoryDao == null) {
                this._tokerTiktokLocalityLookHistoryDao = new com.yunke.repository.db.dao.TokerTiktokLocalityLookHistoryDao_Impl(this);
            }
            return this._tokerTiktokLocalityLookHistoryDao;
        } else {
            return this._tokerTiktokLocalityLookHistoryDao;
        }
    }

    public com.yunke.repository.db.dao.TiktokReplyCommentHistoryDao getTiktokReplyCommentHistoryDao()
    {
        if (this._tiktokReplyCommentHistoryDao == null) {
            if (this._tiktokReplyCommentHistoryDao == null) {
                this._tiktokReplyCommentHistoryDao = new com.yunke.repository.db.dao.TiktokReplyCommentHistoryDao_Impl(this);
            }
            return this._tiktokReplyCommentHistoryDao;
        } else {
            return this._tiktokReplyCommentHistoryDao;
        }
    }

    public com.yunke.repository.db.dao.TokerTiktokSendPrivateHistoryDao getTiktokSendPrivateHistoryDao()
    {
        if (this._tokerTiktokSendPrivateHistoryDao == null) {
            if (this._tokerTiktokSendPrivateHistoryDao == null) {
                this._tokerTiktokSendPrivateHistoryDao = new com.yunke.repository.db.dao.TokerTiktokSendPrivateHistoryDao_Impl(this);
            }
            return this._tokerTiktokSendPrivateHistoryDao;
        } else {
            return this._tokerTiktokSendPrivateHistoryDao;
        }
    }

    public com.yunke.repository.db.dao.TiktokVideoCommentAggregateChatDao getTiktokVideoCommentAggregateChatDao()
    {
        if (this._tiktokVideoCommentAggregateChatDao == null) {
            if (this._tiktokVideoCommentAggregateChatDao == null) {
                this._tiktokVideoCommentAggregateChatDao = new com.yunke.repository.db.dao.TiktokVideoCommentAggregateChatDao_Impl(this);
            }
            return this._tiktokVideoCommentAggregateChatDao;
        } else {
            return this._tiktokVideoCommentAggregateChatDao;
        }
    }

    public com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao getTiktokVideoCommentMessageReplyDao()
    {
        if (this._tiktokVideoCommentMessageReplyDao == null) {
            if (this._tiktokVideoCommentMessageReplyDao == null) {
                this._tiktokVideoCommentMessageReplyDao = new com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao_Impl(this);
            }
            return this._tiktokVideoCommentMessageReplyDao;
        } else {
            return this._tiktokVideoCommentMessageReplyDao;
        }
    }

    public com.yunke.repository.db.dao.TokerTiktokLabelHistoryDao getTokerTiktokLabelHistoryDao()
    {
        if (this._tokerTiktokLabelHistoryDao == null) {
            if (this._tokerTiktokLabelHistoryDao == null) {
                this._tokerTiktokLabelHistoryDao = new com.yunke.repository.db.dao.TokerTiktokLabelHistoryDao_Impl(this);
            }
            return this._tokerTiktokLabelHistoryDao;
        } else {
            return this._tokerTiktokLabelHistoryDao;
        }
    }

    public com.yunke.repository.db.dao.WechatFriendInformationDao getWechatFriendInformationDao()
    {
        if (this._wechatFriendInformationDao == null) {
            if (this._wechatFriendInformationDao == null) {
                this._wechatFriendInformationDao = new com.yunke.repository.db.dao.WechatFriendInformationDao_Impl(this);
            }
            return this._wechatFriendInformationDao;
        } else {
            return this._wechatFriendInformationDao;
        }
    }

    public com.yunke.repository.db.dao.WechatFriendLabelDao getWechatFriendLabelDao()
    {
        if (this._wechatFriendLabelDao == null) {
            if (this._wechatFriendLabelDao == null) {
                this._wechatFriendLabelDao = new com.yunke.repository.db.dao.WechatFriendLabelDao_Impl(this);
            }
            return this._wechatFriendLabelDao;
        } else {
            return this._wechatFriendLabelDao;
        }
    }

    public com.yunke.repository.db.dao.WechatFriendOperationRecordDao getWechatFriendOperationDao()
    {
        if (this._wechatFriendOperationRecordDao == null) {
            if (this._wechatFriendOperationRecordDao == null) {
                this._wechatFriendOperationRecordDao = new com.yunke.repository.db.dao.WechatFriendOperationRecordDao_Impl(this);
            }
            return this._wechatFriendOperationRecordDao;
        } else {
            return this._wechatFriendOperationRecordDao;
        }
    }

    public com.yunke.repository.db.dao.WechatRoomMsgDao getWechatRoomMsgDao()
    {
        if (this._wechatRoomMsgDao == null) {
            if (this._wechatRoomMsgDao == null) {
                this._wechatRoomMsgDao = new com.yunke.repository.db.dao.WechatRoomMsgDao_Impl(this);
            }
            return this._wechatRoomMsgDao;
        } else {
            return this._wechatRoomMsgDao;
        }
    }

    public com.yunke.repository.db.dao.WechatVideoCommentAggregateChatDao getWechatVideoCommentAggregateChatDao()
    {
        if (this._wechatVideoCommentAggregateChatDao == null) {
            if (this._wechatVideoCommentAggregateChatDao == null) {
                this._wechatVideoCommentAggregateChatDao = new com.yunke.repository.db.dao.WechatVideoCommentAggregateChatDao_Impl(this);
            }
            return this._wechatVideoCommentAggregateChatDao;
        } else {
            return this._wechatVideoCommentAggregateChatDao;
        }
    }

    public com.yunke.repository.db.dao.WechatVideoCommentMessageReplyDao getWechatVideoCommentMessageReplyDao()
    {
        if (this._wechatVideoCommentMessageReplyDao == null) {
            if (this._wechatVideoCommentMessageReplyDao == null) {
                this._wechatVideoCommentMessageReplyDao = new com.yunke.repository.db.dao.WechatVideoCommentMessageReplyDao_Impl(this);
            }
            return this._wechatVideoCommentMessageReplyDao;
        } else {
            return this._wechatVideoCommentMessageReplyDao;
        }
    }

    public com.yunke.repository.db.dao.WxzConfigDao getWxzConfigDao()
    {
        if (this._wxzConfigDao == null) {
            if (this._wxzConfigDao == null) {
                this._wxzConfigDao = new com.yunke.repository.db.dao.WxzConfigDao_Impl(this);
            }
            return this._wxzConfigDao;
        } else {
            return this._wxzConfigDao;
        }
    }

    public com.yunke.repository.db.dao.XHSAvatarDao getXhsAvatarDao()
    {
        if (this._xHSAvatarDao == null) {
            if (this._xHSAvatarDao == null) {
                this._xHSAvatarDao = new com.yunke.repository.db.dao.XHSAvatarDao_Impl(this);
            }
            return this._xHSAvatarDao;
        } else {
            return this._xHSAvatarDao;
        }
    }

    public com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao getXhsVideoCommentAggregateChatDao()
    {
        if (this._xhsVideoCommentAggregateChatDao == null) {
            if (this._xhsVideoCommentAggregateChatDao == null) {
                this._xhsVideoCommentAggregateChatDao = new com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao_Impl(this);
            }
            return this._xhsVideoCommentAggregateChatDao;
        } else {
            return this._xhsVideoCommentAggregateChatDao;
        }
    }

    public com.yunke.repository.db.dao.XhsVideoCommentMessageReplyDao getXhsVideoCommentMessageReplyDao()
    {
        if (this._xhsVideoCommentMessageReplyDao == null) {
            if (this._xhsVideoCommentMessageReplyDao == null) {
                this._xhsVideoCommentMessageReplyDao = new com.yunke.repository.db.dao.XhsVideoCommentMessageReplyDao_Impl(this);
            }
            return this._xhsVideoCommentMessageReplyDao;
        } else {
            return this._xhsVideoCommentMessageReplyDao;
        }
    }
}
