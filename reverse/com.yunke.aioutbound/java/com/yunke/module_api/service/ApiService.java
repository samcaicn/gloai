package com.yunke.module_api.service;
public interface ApiService {

    public abstract Object addAndUpdatePlanCustomer(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object addCustomerEditor(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object addCustomerRemark(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object addDocument(okhttp3.MultipartBody$Part p0, kotlin.coroutines.Continuation p1);

    public abstract Object addRelationContacts(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object addWechat(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object addWechatSingle(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object allProgresses(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object analyze2(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object axbAddSeats(String p0, String p1, kotlin.coroutines.Continuation p2);

    public abstract Object axbChangeBindPhone(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object baiRongCallFinish(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object baiRongCallSim(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object balanceAlert(kotlin.coroutines.Continuation p0);

    public abstract Object balanceList(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object batchAddCustomerGroupId(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object bindBaiRongAgent(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object bindCustomerLabels(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object callProxyAxbBindTelX(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object callProxyBindPhone(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object callProxyCallOut(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object callToWordsAsr(java.util.Map p0, kotlin.coroutines.Continuation p1);

    public abstract Object changeFollowUser(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object changeStatus(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object checkAiRealtimeAssist(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object checkAndGetUsers(String p0, okhttp3.RequestBody p1, kotlin.coroutines.Continuation p2);

    public abstract Object checkBaiRongSupport(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object checkBlackList(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object checkCode(String p0, okhttp3.RequestBody p1, kotlin.coroutines.Continuation p2);

    public abstract Object checkCompanyBalance(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object checkMaxCallNum(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object checkPhone(String p0, okhttp3.RequestBody p1, kotlin.coroutines.Continuation p2);

    public abstract Object checkTaskSubStatus(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object checkTaskSubStatus1(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object checkTaskSubStatus2(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object claimSeaCustomer(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object clone(String p0, okhttp3.RequestBody p1, kotlin.coroutines.Continuation p2);

    public abstract Object companyPromptConfig(kotlin.coroutines.Continuation p0);

    public abstract Object companyUnifiedExec(kotlin.coroutines.Continuation p0);

    public abstract Object createXiaoouQwenVoice(okhttp3.MultipartBody$Part p0, String p1, kotlin.coroutines.Continuation p2);

    public abstract Object createXiaoouVoice(okhttp3.RequestBody p0, okhttp3.MultipartBody$Part p1, String p2, okhttp3.RequestBody p3, okhttp3.RequestBody p4, kotlin.coroutines.Continuation p5);

    public abstract Object customerDetailUrl(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object deductionRecord(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object deductionRecordById(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object delCustomerEditor(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object delRelationContacts(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object deleteCustomer(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object deleteDocument(long p0, kotlin.coroutines.Continuation p1);

    public abstract Object deleteKnowledge(long p0, kotlin.coroutines.Continuation p1);

    public abstract Object deleteKnowledge(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object deleteScript(long p0, kotlin.coroutines.Continuation p1);

    public abstract Object deleteScriptById(long p0, kotlin.coroutines.Continuation p1);

    public abstract Object deviceOnlineCheckPhone(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object doubaoRetrieve(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object editScript(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object editTask(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object extractFromDocument(okhttp3.MultipartBody$Part p0, kotlin.coroutines.Continuation p1);

    public abstract Object faqDelete(long p0, kotlin.coroutines.Continuation p1);

    public abstract Object faqEdit(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object faqSearch(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object findCustomerBySeaId(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object findDeleteRule(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object generateAIAgentCall(String p0, kotlin.coroutines.Continuation p1);

    public abstract Object getAIocAuthAndType(String p0, String p1, kotlin.coroutines.Continuation p2);

    public abstract Object getAgentInfo(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getAiASRToken(kotlin.coroutines.Continuation p0);

    public abstract Object getAiAuthInfo(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getAiocAuthV2(kotlin.coroutines.Continuation p0);

    public abstract Object getBaiRongAgentList(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getBaiRongRoomInfo(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getBaiRongTags(kotlin.coroutines.Continuation p0);

    public abstract Object getBindWorkCard(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getBindingWechat(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getBucket(kotlin.coroutines.Continuation p0);

    public abstract Object getBucketMap(kotlin.coroutines.Continuation p0);

    public abstract Object getByPromptContent(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getCallLogSummary(String p0, kotlin.coroutines.Continuation p1);

    public abstract Object getCallProxyBinds(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getCallSummary(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getCallTags(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getCompanyBalance(kotlin.coroutines.Continuation p0);

    public abstract Object getCompanyCallConfig(kotlin.coroutines.Continuation p0);

    public abstract Object getContactsList(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getCustomerTimeline(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getCustomerTimelineAt(String p0, okhttp3.RequestBody p1, kotlin.coroutines.Continuation p2);

    public abstract Object getEnvDomain(kotlin.coroutines.Continuation p0);

    public abstract Object getFaqSimpleList(kotlin.coroutines.Continuation p0);

    public abstract Object getFilterTaskList(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getFollowPlanCustomer(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getGptRealtimeConfig(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getHangupMsg(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getHistoryStatistics(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getInterestedCustomerList(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getIsShowFields(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getKnowledgeList(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getLabelByCustomerId(String p0, kotlin.coroutines.Continuation p1);

    public abstract Object getManageCustomerList(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getModelDetail(kotlin.coroutines.Continuation p0);

    public abstract Object getModelList(String p0, okhttp3.RequestBody p1, kotlin.coroutines.Continuation p2);

    public abstract Object getOmniConfig(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getOnlineQueryConfig(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getOrderStatus(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getOtherCallInfo(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getOutPhoneList(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getPersona(kotlin.coroutines.Continuation p0);

    public abstract Object getPersonnelList(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getPhoneConf(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getPlanCustomer(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getPlanCustomerDetail(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getPrompt(kotlin.coroutines.Continuation p0);

    public abstract Object getPutObjToken(kotlin.coroutines.Continuation p0);

    public abstract Object getRealTimeRecognitionConfig(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getRealtimeVoiceInfo(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getRechargeConfig(kotlin.coroutines.Continuation p0);

    public abstract Object getRecordingByCallId(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getRegionList(String p0, kotlin.coroutines.Continuation p1);

    public abstract Object getRelationContacts(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getScriptDetail(long p0, kotlin.coroutines.Continuation p1);

    public abstract Object getScriptList(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getSeaAuthList(kotlin.coroutines.Continuation p0);

    public abstract Object getSeasCustomerList(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getSipAccount(kotlin.coroutines.Continuation p0);

    public abstract Object getSipRegisterConfig(kotlin.coroutines.Continuation p0);

    public abstract Object getSmsTemplateList(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getSpeakerIdList(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getSubTaskInfo(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getTagTemplateList(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getTaskDetail2(String p0, kotlin.coroutines.Continuation p1);

    public abstract Object getTaskDetailList(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getTaskList(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getTaskStatistics(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getTemplateDetail(String p0, kotlin.coroutines.Continuation p1);

    public abstract Object getTodayStatistics(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getTrainStatus(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getUserCallHistory(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getUserInfo(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getUserKnowledgeBaseList(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getUserSc10Version(kotlin.coroutines.Continuation p0);

    public abstract Object getUsersByLoginUserPhone(kotlin.coroutines.Continuation p0);

    public abstract Object getVerificationCode(String p0, okhttp3.RequestBody p1, kotlin.coroutines.Continuation p2);

    public abstract Object getVoiceList(String p0, kotlin.coroutines.Continuation p1);

    public abstract Object getWhbAppLastVersion(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getWhbAppLastVersionWithoutLogin(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getWorkModelList(kotlin.coroutines.Continuation p0);

    public abstract Object getWorkbenchAuth(kotlin.coroutines.Continuation p0);

    public abstract Object getXiaoouQwenVoiceList(String p0, kotlin.coroutines.Continuation p1);

    public abstract Object getXiaoouVoiceList(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getXinghuoCustomerUrl(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object giftPersonalUserBalance(kotlin.coroutines.Continuation p0);

    public abstract Object groupDelete(long p0, kotlin.coroutines.Continuation p1);

    public abstract Object groupEdit(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object groupSearch(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object isBaiRongConfigOpen(kotlin.coroutines.Continuation p0);

    public abstract Object jingClueListPhones(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object jingCompanyListPhones(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object jingGetLoginUrl(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object jingQueryCompanyDetail(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object jingQueryCompanyDetailList(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object jingQueryCustomerDetailList(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object keyword(kotlin.coroutines.Continuation p0);

    public abstract Object lexQuery(String p0, String p1, String p2, String p3, okhttp3.RequestBody p4, kotlin.coroutines.Continuation p5);

    public abstract Object lexValid(String p0, String p1, String p2, String p3, okhttp3.RequestBody p4, kotlin.coroutines.Continuation p5);

    public abstract Object listAccountOptions(String p0, kotlin.coroutines.Continuation p1);

    public abstract Object listPlatformOptions(kotlin.coroutines.Continuation p0);

    public abstract Object loginByPassword(String p0, okhttp3.RequestBody p1, kotlin.coroutines.Continuation p2);

    public abstract Object loginByVCode(String p0, okhttp3.RequestBody p1, kotlin.coroutines.Continuation p2);

    public abstract Object loginByWechat(String p0, okhttp3.RequestBody p1, kotlin.coroutines.Continuation p2);

    public abstract Object missionCustomer(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object modelUsageReport(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object monthlySubscriptionsByConfig(kotlin.coroutines.Continuation p0);

    public abstract Object openNotify(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object openSpeakerId(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object passwordForgot(String p0, okhttp3.RequestBody p1, kotlin.coroutines.Continuation p2);

    public abstract Object phoneValidate(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object postCustomerAssist(String p0, okhttp3.RequestBody p1, kotlin.coroutines.Continuation p2);

    public abstract Object postMessage(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object postMessageSingle(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object printLog(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object putCallRecord(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object queryBindWechatFriends(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object queryBindingOrRecordByCustomer(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object queryCompanyConfigs(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object queryContractNumbers(String p0, kotlin.coroutines.Continuation p1);

    public abstract Object queryCustomerGroupList(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object queryCustomerLabels(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object queryIndustryClassify(kotlin.coroutines.Continuation p0);

    public abstract Object queryQiXin(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object queryQixinDetail(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object queryQyWechat(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object received(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object rechargeAlert(kotlin.coroutines.Continuation p0);

    public abstract Object rechargePackage(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object rechargeRecordById(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object recognizeAllText(okhttp3.MultipartBody$Part p0, kotlin.coroutines.Continuation p1);

    public abstract Object registerCompanyStep2(String p0, okhttp3.RequestBody p1, kotlin.coroutines.Continuation p2);

    public abstract Object registerPersonal(String p0, okhttp3.RequestBody p1, kotlin.coroutines.Continuation p2);

    public abstract Object replyDetectionCheck(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object reportCallContent(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object reportCallRecord(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object riskNumberPush(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object saveBaiRongTask(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object saveModel(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object saveOrUpdateDeviceOnline(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object savePersona(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object saveRechargeRecord(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object saveRecording(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object saveScript(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object saveSettingConfig(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object saveTask(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object searchDocument(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object searchPersonnel(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object selectAiByCustomerId(String p0, kotlin.coroutines.Continuation p1);

    public abstract Object selectScVersion(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object selectScript(long p0, kotlin.coroutines.Continuation p1);

    public abstract Object setBatchCusLevel(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object shanXin(String p0, okhttp3.RequestBody p1, kotlin.coroutines.Continuation p2);

    public abstract Object singleRoomJoin(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object skbClueChannelPermission(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object skbClueListPhones(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object skbCompanyListPhones(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object skbGetLoginUrl(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object skbQueryClueList(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object skbQueryCompanyList(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object skbQueryPhoneNumbers(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object skbUpdateAiCallTaskTime(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object smsReport(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object smsSend(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object startWorkCardAudio(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object stopWorkCardAudio(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object subscriptionPlan(kotlin.coroutines.Continuation p0);

    public abstract Object switchUserSubject(String p0, okhttp3.RequestBody p1, kotlin.coroutines.Continuation p2);

    public abstract Object taskLog(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object turnOnTimeCallDuration(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object updateAIAgent(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object updateAndPublishAgent(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object updateBlacklist(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object updateCustomerProgress(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object updateCustomerReadStatus(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object updateDeviceCallState(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object updateHangUpType(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object updateIsAiAnswer(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object updateKnowledgeBase(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object updateNameRemark(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object updatePrompt(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object updateRecordFrom(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object updateRiskNumber(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object updateTaskPauseStatus(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object updateTaskStatus(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object updateTaskSubStatus(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object updateTipType(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object updateUserInfo(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object updateUserPhone(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object uploadCallFile(String p0, String p1, String p2, String p3, String p4, String p5, kotlin.coroutines.Continuation p6);

    public abstract Object uploadCallFileHttp(okhttp3.RequestBody p0, okhttp3.RequestBody p1, okhttp3.RequestBody p2, okhttp3.RequestBody p3, okhttp3.RequestBody p4, okhttp3.RequestBody p5, okhttp3.MultipartBody$Part p6, kotlin.coroutines.Continuation p7);

    public abstract Object uploadCallRecord(String p0, okhttp3.RequestBody p1, kotlin.coroutines.Continuation p2);

    public abstract Object uploadCustomFile(okhttp3.MultipartBody$Part p0, kotlin.coroutines.Continuation p1);

    public abstract Object uploadGreetingFile(okhttp3.MultipartBody$Part p0, kotlin.coroutines.Continuation p1);

    public abstract Object uploadHeadImage(java.util.Map p0, kotlin.coroutines.Continuation p1);

    public abstract Object uploadLog(String p0, okhttp3.MultipartBody$Part p1, okhttp3.RequestBody p2, okhttp3.RequestBody p3, okhttp3.RequestBody p4, okhttp3.RequestBody p5, okhttp3.RequestBody p6, okhttp3.RequestBody p7, okhttp3.RequestBody p8, okhttp3.RequestBody p9, okhttp3.RequestBody p10, kotlin.coroutines.Continuation p11);

    public abstract Object uploadUnConnectedRecord(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object voiceCardDecrypt(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object voiceClone(okhttp3.RequestBody p0, okhttp3.MultipartBody$Part p1, kotlin.coroutines.Continuation p2);

    public abstract Object voiceGet(kotlin.coroutines.Continuation p0);

    public abstract Object voiceGetCloneTextExample(kotlin.coroutines.Continuation p0);

    public abstract Object voiceTTS(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object voiceTrain(okhttp3.RequestBody p0, okhttp3.MultipartBody$Part p1, kotlin.coroutines.Continuation p2);

    public abstract Object voiceTrain(okhttp3.RequestBody p0, okhttp3.RequestBody p1, okhttp3.RequestBody p2, okhttp3.RequestBody p3, okhttp3.MultipartBody$Part p4, kotlin.coroutines.Continuation p5);

    public abstract Object voiceTts(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object wechatBindPhone(String p0, okhttp3.RequestBody p1, kotlin.coroutines.Continuation p2);

    public abstract Object writeFollowUp(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object xiaomiCloneVoice(okhttp3.MultipartBody$Part p0, okhttp3.RequestBody p1, okhttp3.RequestBody p2, kotlin.coroutines.Continuation p3);

    public abstract Object xiaomiGenerateAIAgentCall(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object xiaomiGetDataChannelCredential(String p0, kotlin.coroutines.Continuation p1);

    public abstract Object xiaomiGetSpeakerIdList(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object xiaomiUpdateAndPublishAgent(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);
}
