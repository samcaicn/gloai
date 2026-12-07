package com.yunke.common.net.entity;
public class TaskEntity implements x2.b {
    private java.util.List addFriendInfo;
    private String addScene;
    private java.util.List assWxNews;
    private java.util.List bulkFriends;
    private java.util.List comments;
    private String companyId;
    private String condition;
    private java.util.List conditionContents;
    private String content;
    public String coverPhone;
    private String createTime;
    private String createUserId;
    private String createUserName;
    private String createUserRoleName;
    private String doStatus;
    private int doneQuan;
    private java.util.List editRemarks;
    private String effectiveTime;
    private String endTime;
    private String executeRemark;
    private String executeType;
    private String expandItem1;
    public String expandItem2;
    public String expandItem3;
    private com.yunke.repository.model.TiktokGrowUpSettingEntity farmConfig;
    private String finishTime;
    private java.util.List groups;
    private String headerImg;
    private String id;
    private String imagePath;
    public String immediateExecute;
    private com.yunke.repository.model.WechatVideoCommentTaskModel interactConfig;
    private int intervalTime;
    private int isAutoTran;
    private String isCondition;
    private boolean isDefault;
    private int isEffectiveTime;
    private int isPopup;
    private java.util.List labelTasks;
    private String labels;
    private String labelsValue;
    private String lastShareTime;
    private String lastShareTimeSelf;
    private String location;
    private com.yunke.common.net.entity.MaterialPageListEntity material;
    private int materialId;
    private String materialSource;
    private java.util.List materials;
    private int num;
    private String phone;
    private com.yunke.common.net.entity.ScriptLibraryEntity phrasery;
    private java.util.List posterUrls;
    private java.util.List posters;
    private java.util.List pullGroups;
    private String remark;
    private com.yunke.common.net.entity.TaskRewardEntity reward;
    private java.util.List salesCustomerInfo;
    private int searchType;
    private String sendType;
    private int spaceType;
    private String startTime;
    private int status;
    private Integer tagSendType;
    private String taskKey;
    private String taskName;
    private String taskProgress;
    private int taskQuan;
    private String taskStatus;
    private String taskType;
    private String taskTypeQ;
    private com.yunke.common.net.entity.TiktokVideoPromotionConfigEntity tiktokVideoPromotionConfig;
    private String title;
    private String topic;
    private long totalExecutionsTodayNumber;
    private com.yunke.common.net.entity.XhsSmartEntity tui;
    private int type;
    private String userName;
    private int userNum;
    private com.yunke.common.net.entity.WaterArmyConfigEntity waterArmyConfig;
    private Integer wechatIndex;
    private com.yunke.repository.model.WechatVideoTaskConfigModel wechatVideoTaskConfig;
    private String workEndTime;
    private String workStartTime;

    public TaskEntity()
    {
        this.type = 0;
        this.isAutoTran = 1;
        this.taskTypeQ = "";
        this.totalExecutionsTodayNumber = 0;
        this.tagSendType = Integer.valueOf(0);
        return;
    }

    public com.yunke.common.net.entity.TaskEntity content(String p1)
    {
        this.content = p1;
        return this;
    }

    public java.util.List getAddFriendInfo()
    {
        return this.addFriendInfo;
    }

    public String getAddScene()
    {
        return this.addScene;
    }

    public java.util.List getAssWxNews()
    {
        return this.assWxNews;
    }

    public java.util.List getBulkFriends()
    {
        return this.bulkFriends;
    }

    public java.util.List getComments()
    {
        return this.comments;
    }

    public String getCompanyId()
    {
        return this.companyId;
    }

    public String getCondition()
    {
        return this.condition;
    }

    public java.util.List getConditionContents()
    {
        return this.conditionContents;
    }

    public String getContent()
    {
        if (!"4".equals(this.taskType)) {
            if (com.yunke.common.net.entity.MaterialTypeEnum.TYPE_TEXT.getType() != this.type) {
                String v0_1 = this.remark;
                if (v0_1 != null) {
                    return v0_1;
                } else {
                    return "";
                }
            } else {
                String v0_2 = this.content;
                if (v0_2 != null) {
                    return v0_2;
                } else {
                    return "";
                }
            }
        } else {
            String v0_3 = this.remark;
            if (v0_3 != null) {
                return v0_3;
            } else {
                return "";
            }
        }
    }

    public String getCoverPhone()
    {
        if (!android.text.TextUtils.isEmpty(this.coverPhone)) {
            return this.coverPhone;
        } else {
            return "";
        }
    }

    public String getCreateTime()
    {
        return this.createTime;
    }

    public String getCreateUserId()
    {
        return this.createUserId;
    }

    public String getCreateUserName()
    {
        return this.createUserName;
    }

    public String getCreateUserRoleName()
    {
        return this.createUserRoleName;
    }

    public String getDoStatus()
    {
        return this.doStatus;
    }

    public int getDoneQuan()
    {
        return this.doneQuan;
    }

    public java.util.List getEditRemarks()
    {
        return this.editRemarks;
    }

    public String getEffectiveTime()
    {
        return this.effectiveTime;
    }

    public String getEndTime()
    {
        return this.endTime;
    }

    public String getExecuteRemark()
    {
        return this.executeRemark;
    }

    public String getExecuteType()
    {
        return this.executeType;
    }

    public String getExpandItem1()
    {
        return this.expandItem1;
    }

    public String getExpandItem2()
    {
        return this.expandItem2;
    }

    public String getExpandItem3()
    {
        return this.expandItem3;
    }

    public com.yunke.repository.model.TiktokGrowUpSettingEntity getFarmConfig()
    {
        return this.farmConfig;
    }

    public String getFileUrl()
    {
        if (com.yunke.common.net.entity.MaterialTypeEnum.TYPE_FILE != com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(this.type)) {
            return 0;
        } else {
            return this.content;
        }
    }

    public String getFinishTime()
    {
        return this.finishTime;
    }

    public java.util.List getGroups()
    {
        return this.groups;
    }

    public String getHeaderImg()
    {
        return this.headerImg;
    }

    public String getId()
    {
        return this.id;
    }

    public String getImagePath()
    {
        return this.imagePath;
    }

    public String getImmediateExecute()
    {
        return this.immediateExecute;
    }

    public com.yunke.repository.model.WechatVideoCommentTaskModel getInteractConfig()
    {
        return this.interactConfig;
    }

    public int getIntervalTime()
    {
        return this.intervalTime;
    }

    public int getIsAutoTran()
    {
        return this.isAutoTran;
    }

    public String getIsCondition()
    {
        if (!android.text.TextUtils.isEmpty(this.isCondition)) {
            return this.isCondition;
        } else {
            return "";
        }
    }

    public int getIsEffectiveTime()
    {
        return this.isEffectiveTime;
    }

    public int getIsPopup()
    {
        return this.isPopup;
    }

    public java.util.List getLabelTasks()
    {
        return this.labelTasks;
    }

    public String getLabels()
    {
        return this.labels;
    }

    public String getLabelsValue()
    {
        return this.labelsValue;
    }

    public String getLastShareTime()
    {
        return this.lastShareTime;
    }

    public String getLastShareTimeSelf()
    {
        return this.lastShareTimeSelf;
    }

    public String getLinkUrl()
    {
        if (com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK != com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(this.type)) {
            return "";
        } else {
            return this.content;
        }
    }

    public String getLocation()
    {
        return this.location;
    }

    public com.yunke.common.net.entity.MaterialPageListEntity getMaterial()
    {
        return this.material;
    }

    public int getMaterialId()
    {
        return this.materialId;
    }

    public String getMaterialSource()
    {
        return this.materialSource;
    }

    public java.util.List getMaterials()
    {
        return this.materials;
    }

    public int getNum()
    {
        return this.num;
    }

    public String getPhone()
    {
        return this.phone;
    }

    public com.yunke.common.net.entity.ScriptLibraryEntity getPhrasery()
    {
        return this.phrasery;
    }

    public int getPicCount()
    {
        if (!android.text.TextUtils.isEmpty(this.content)) {
            int v0_2 = com.yunke.common.net.entity.TaskEntity$1.$SwitchMap$com$yunke$common$net$entity$MaterialTypeEnum[com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(this.type).ordinal()];
            if (v0_2 == 1) {
                return this.getPics().size();
            } else {
                if (v0_2 == 2) {
                    return this.getVideos().size();
                } else {
                    return 0;
                }
            }
        } else {
            return 0;
        }
    }

    public String getPicUrlContent()
    {
        if (com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC != com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(this.type)) {
            return "";
        } else {
            return this.content;
        }
    }

    public java.util.List getPics()
    {
        if ((com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC != com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(this.type)) || (android.text.TextUtils.isEmpty(this.content))) {
            return 0;
        } else {
            return java.util.Arrays.asList(this.content.split(","));
        }
    }

    public java.util.List getPosterUrls()
    {
        return this.posterUrls;
    }

    public java.util.List getPosters()
    {
        return this.posters;
    }

    public java.util.List getPullGroups()
    {
        return this.pullGroups;
    }

    public String getRemark()
    {
        return this.remark;
    }

    public com.yunke.common.net.entity.TaskRewardEntity getReward()
    {
        return this.reward;
    }

    public java.util.List getSalesCustomerInfo()
    {
        return this.salesCustomerInfo;
    }

    public int getSearchType()
    {
        return this.searchType;
    }

    public String getSendType()
    {
        return this.sendType;
    }

    public int getShowTaskType()
    {
        String v1_0 = 0;
        if ((!this.isMaterialSource()) || ((this.material.getMsgs() == null) || (this.material.getMsgs().isEmpty()))) {
            if ((!this.isPhraserySource()) || (!"1".equals(this.taskType))) {
                return this.type;
            } else {
                String v0_9 = this.phrasery.getMsgs().iterator();
                int v2_1 = 0;
                while(true) {
                    int v4 = 1;
                    if (!v0_9.hasNext()) {
                        break;
                    }
                    String v3_7 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v0_9.next());
                    if (!"3".equals(v3_7.getType())) {
                        if ("2".equals(v3_7.getType())) {
                            v2_1 = 1;
                        }
                    } else {
                        v1_0 = 1;
                    }
                }
                if (v1_0 == null) {
                    if (v2_1 != 0) {
                        v4 = 2;
                    }
                } else {
                    v4 = 3;
                }
                String v0_11 = new StringBuilder();
                v0_11.append("---发圈话术库getShowTaskType: msgs数=");
                v0_11.append(this.phrasery.getMsgs().size());
                v0_11.append(" hasVideo=");
                v0_11.append(v1_0);
                v0_11.append(" hasPic=");
                v0_11.append(v2_1);
                v0_11.append(" 判定showType=");
                v0_11.append(v4);
                com.yunke.util.j.c("wxz", v0_11.toString());
                return v4;
            }
        } else {
            try {
                return Integer.parseInt(((com.yunke.common.net.entity.MaterialMsgsEntity) this.material.getMsgs().get(0)).getType());
            } catch (Exception) {
                return 0;
            }
        }
    }

    public int getSpaceType()
    {
        return this.spaceType;
    }

    public String getStartTime()
    {
        if (!android.text.TextUtils.isEmpty(this.startTime)) {
            return this.startTime;
        } else {
            return "";
        }
    }

    public int getStatus()
    {
        return this.status;
    }

    public Integer getTagSendType()
    {
        return this.tagSendType;
    }

    public String getTaskKey()
    {
        return this.taskKey;
    }

    public String getTaskName()
    {
        return this.taskName;
    }

    public String getTaskProgress()
    {
        return this.taskProgress;
    }

    public int getTaskQuan()
    {
        return this.taskQuan;
    }

    public String getTaskStatus()
    {
        return this.taskStatus;
    }

    public String getTaskType()
    {
        return this.taskType;
    }

    public String getTaskTypeQ()
    {
        if (!android.text.TextUtils.isEmpty(this.taskTypeQ)) {
            return this.taskTypeQ;
        } else {
            return "";
        }
    }

    public com.yunke.common.net.entity.TiktokVideoPromotionConfigEntity getTiktokVideoPromotionConfig()
    {
        return this.tiktokVideoPromotionConfig;
    }

    public String getTitle()
    {
        return this.title;
    }

    public String getTopic()
    {
        return this.topic;
    }

    public long getTotalExecutionsTodayNumber()
    {
        return this.totalExecutionsTodayNumber;
    }

    public com.yunke.common.net.entity.XhsSmartEntity getTui()
    {
        return this.tui;
    }

    public int getType()
    {
        return this.type;
    }

    public String getUrlContent()
    {
        String v0 = this.content;
        if (v0 == null) {
            v0 = "";
        }
        return v0;
    }

    public String getUserName()
    {
        return this.userName;
    }

    public int getUserNum()
    {
        return this.userNum;
    }

    public String getVideoUrl()
    {
        if (com.yunke.common.net.entity.MaterialTypeEnum.TYPE_VIDEO != com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(this.type)) {
            return "";
        } else {
            return this.content;
        }
    }

    public java.util.List getVideos()
    {
        if ((com.yunke.common.net.entity.MaterialTypeEnum.TYPE_VIDEO != com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(this.type)) || (android.text.TextUtils.isEmpty(this.content))) {
            return 0;
        } else {
            return java.util.Arrays.asList(this.content.split(","));
        }
    }

    public com.yunke.common.net.entity.WaterArmyConfigEntity getWaterArmyConfig()
    {
        return this.waterArmyConfig;
    }

    public Integer getWechatIndex()
    {
        return this.wechatIndex;
    }

    public com.yunke.repository.model.WechatVideoTaskConfigModel getWechatVideoTaskConfig()
    {
        return this.wechatVideoTaskConfig;
    }

    public String getWorkEndTime()
    {
        return this.workEndTime;
    }

    public String getWorkStartTime()
    {
        return this.workStartTime;
    }

    public boolean isAiMaterial()
    {
        return "8".equals(this.materialSource);
    }

    public boolean isDefault()
    {
        return this.isDefault;
    }

    public boolean isMaterialSource()
    {
        if ("6".equals(this.materialSource)) {
            int v0_7 = this.material;
            if ((v0_7 != 0) && ((v0_7.getMsgs() != null) && (this.material.getMsgs().size() > 0))) {
                return 1;
            }
        }
        return 0;
    }

    public boolean isPhraserySource()
    {
        if ("7".equals(this.materialSource)) {
            int v0_7 = this.phrasery;
            if ((v0_7 != 0) && ((v0_7.getMsgs() != null) && (this.phrasery.getMsgs().size() > 0))) {
                return 1;
            }
        }
        return 0;
    }

    public boolean isTaskMaterialSource()
    {
        if ("5".equals(this.materialSource)) {
            int v0_7 = this.material;
            if ((v0_7 != 0) && ((v0_7.getMsgs() != null) && (this.material.getMsgs().size() > 0))) {
                return 1;
            }
        }
        return 0;
    }

    public void setAddFriendInfo(java.util.List p1)
    {
        this.addFriendInfo = p1;
        return;
    }

    public void setAddScene(String p1)
    {
        this.addScene = p1;
        return;
    }

    public void setAssWxNews(java.util.List p1)
    {
        this.assWxNews = p1;
        return;
    }

    public void setComments(java.util.List p1)
    {
        this.comments = p1;
        return;
    }

    public void setCompanyId(String p1)
    {
        this.companyId = p1;
        return;
    }

    public void setCondition(String p1)
    {
        this.condition = p1;
        return;
    }

    public void setConditionContents(java.util.List p1)
    {
        this.conditionContents = p1;
        return;
    }

    public void setContent(String p1)
    {
        this.content = p1;
        return;
    }

    public void setCreateTime(String p1)
    {
        this.createTime = p1;
        return;
    }

    public void setCreateUserId(String p1)
    {
        this.createUserId = p1;
        return;
    }

    public void setCreateUserName(String p1)
    {
        this.createUserName = p1;
        return;
    }

    public void setCreateUserRoleName(String p1)
    {
        this.createUserRoleName = p1;
        return;
    }

    public void setDefault(boolean p1)
    {
        this.isDefault = p1;
        return;
    }

    public void setDoStatus(String p1)
    {
        this.doStatus = p1;
        return;
    }

    public void setDoneQuan(int p1)
    {
        this.doneQuan = p1;
        return;
    }

    public void setEditRemarks(java.util.List p1)
    {
        this.editRemarks = p1;
        return;
    }

    public void setEffectiveTime(String p1)
    {
        this.effectiveTime = p1;
        return;
    }

    public void setEndTime(String p1)
    {
        this.endTime = p1;
        return;
    }

    public void setExecuteRemark(String p1)
    {
        this.executeRemark = p1;
        return;
    }

    public void setExecuteType(String p1)
    {
        this.executeType = p1;
        return;
    }

    public void setExpandItem2(String p1)
    {
        this.expandItem2 = p1;
        return;
    }

    public void setExpandItem3(String p1)
    {
        this.expandItem3 = p1;
        return;
    }

    public void setFarmConfig(com.yunke.repository.model.TiktokGrowUpSettingEntity p1)
    {
        this.farmConfig = p1;
        return;
    }

    public void setFinishTime(String p1)
    {
        this.finishTime = p1;
        return;
    }

    public void setGroups(java.util.List p1)
    {
        this.groups = p1;
        return;
    }

    public void setHeaderImg(String p1)
    {
        this.headerImg = p1;
        return;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public void setImagePath(String p1)
    {
        this.imagePath = p1;
        return;
    }

    public void setInteractConfig(com.yunke.repository.model.WechatVideoCommentTaskModel p1)
    {
        this.interactConfig = p1;
        return;
    }

    public void setIntervalTime(int p1)
    {
        this.intervalTime = p1;
        return;
    }

    public void setIsAutoTran(int p1)
    {
        this.isAutoTran = p1;
        return;
    }

    public void setIsCondition(String p1)
    {
        this.isCondition = p1;
        return;
    }

    public void setIsEffectiveTime(int p1)
    {
        this.isEffectiveTime = p1;
        return;
    }

    public void setIsPopup(int p1)
    {
        this.isPopup = p1;
        return;
    }

    public void setLabelTasks(java.util.List p1)
    {
        this.labelTasks = p1;
        return;
    }

    public void setLabels(String p1)
    {
        this.labels = p1;
        return;
    }

    public void setLabelsValue(String p1)
    {
        this.labelsValue = p1;
        return;
    }

    public void setLastShareTime(String p1)
    {
        this.lastShareTime = p1;
        return;
    }

    public void setLastShareTimeSelf(String p1)
    {
        this.lastShareTimeSelf = p1;
        return;
    }

    public void setLocation(String p1)
    {
        this.location = p1;
        return;
    }

    public void setMaterial(com.yunke.common.net.entity.MaterialPageListEntity p1)
    {
        this.material = p1;
        return;
    }

    public void setMaterialId(int p1)
    {
        this.materialId = p1;
        return;
    }

    public void setMaterialSource(String p1)
    {
        this.materialSource = p1;
        return;
    }

    public void setMaterials(java.util.List p1)
    {
        this.materials = p1;
        return;
    }

    public void setNum(int p1)
    {
        this.num = p1;
        return;
    }

    public void setPhone(String p1)
    {
        this.phone = p1;
        return;
    }

    public void setPhrasery(com.yunke.common.net.entity.ScriptLibraryEntity p1)
    {
        this.phrasery = p1;
        return;
    }

    public void setPosterUrls(java.util.List p1)
    {
        this.posterUrls = p1;
        return;
    }

    public void setPosters(java.util.List p1)
    {
        this.posters = p1;
        return;
    }

    public void setRemark(String p1)
    {
        this.remark = p1;
        return;
    }

    public void setSalesCustomerInfo(java.util.List p1)
    {
        this.salesCustomerInfo = p1;
        return;
    }

    public void setSearchType(int p1)
    {
        this.searchType = p1;
        return;
    }

    public void setSendType(String p1)
    {
        this.sendType = p1;
        return;
    }

    public void setSpaceType(int p1)
    {
        this.spaceType = p1;
        return;
    }

    public void setStartTime(String p1)
    {
        this.startTime = p1;
        return;
    }

    public void setStatus(int p1)
    {
        this.status = p1;
        return;
    }

    public void setTagSendType(Integer p1)
    {
        this.tagSendType = p1;
        return;
    }

    public void setTaskKey(String p1)
    {
        this.taskKey = p1;
        return;
    }

    public void setTaskName(String p1)
    {
        this.taskName = p1;
        return;
    }

    public void setTaskProgress(String p1)
    {
        this.taskProgress = p1;
        return;
    }

    public void setTaskQuan(int p1)
    {
        this.taskQuan = p1;
        return;
    }

    public void setTaskStatus(String p1)
    {
        this.taskStatus = p1;
        return;
    }

    public void setTaskType(String p1)
    {
        this.taskType = p1;
        return;
    }

    public void setTaskTypeQ(String p1)
    {
        this.taskTypeQ = p1;
        return;
    }

    public void setTiktokVideoPromotionConfig(com.yunke.common.net.entity.TiktokVideoPromotionConfigEntity p1)
    {
        this.tiktokVideoPromotionConfig = p1;
        return;
    }

    public void setTitle(String p1)
    {
        this.title = p1;
        return;
    }

    public void setTopic(String p1)
    {
        this.topic = p1;
        return;
    }

    public void setTotalExecutionsTodayNumber(long p1)
    {
        this.totalExecutionsTodayNumber = p1;
        return;
    }

    public void setTui(com.yunke.common.net.entity.XhsSmartEntity p1)
    {
        this.tui = p1;
        return;
    }

    public void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public void setUserName(String p1)
    {
        this.userName = p1;
        return;
    }

    public void setUserNum(int p1)
    {
        this.userNum = p1;
        return;
    }

    public void setWaterArmyConfig(com.yunke.common.net.entity.WaterArmyConfigEntity p1)
    {
        this.waterArmyConfig = p1;
        return;
    }

    public void setWechatIndex(Integer p1)
    {
        this.wechatIndex = p1;
        return;
    }

    public void setWechatVideoTaskConfig(com.yunke.repository.model.WechatVideoTaskConfigModel p1)
    {
        this.wechatVideoTaskConfig = p1;
        return;
    }

    public void setWorkEndTime(String p1)
    {
        this.workEndTime = p1;
        return;
    }

    public void setWorkStartTime(String p1)
    {
        this.workStartTime = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("TaskEntity{type=");
        v0_1.append(this.type);
        v0_1.append(", id=\'");
        v0_1.append(this.id);
        v0_1.append(39);
        v0_1.append(", content=\'");
        v0_1.append(this.content);
        v0_1.append(39);
        v0_1.append(", companyId=\'");
        v0_1.append(this.companyId);
        v0_1.append(39);
        v0_1.append(", createUserId=\'");
        v0_1.append(this.createUserId);
        v0_1.append(39);
        v0_1.append(", userName=\'");
        v0_1.append(this.userName);
        v0_1.append(39);
        v0_1.append(", headerImg=\'");
        v0_1.append(this.headerImg);
        v0_1.append(39);
        v0_1.append(", phone=\'");
        v0_1.append(this.phone);
        v0_1.append(39);
        v0_1.append(", spaceType=");
        v0_1.append(this.spaceType);
        v0_1.append(", taskQuan=");
        v0_1.append(this.taskQuan);
        v0_1.append(", doneQuan=");
        v0_1.append(this.doneQuan);
        v0_1.append(", labels=\'");
        v0_1.append(this.labels);
        v0_1.append(39);
        v0_1.append(", labelsValue=\'");
        v0_1.append(this.labelsValue);
        v0_1.append(39);
        v0_1.append(", remark=\'");
        v0_1.append(this.remark);
        v0_1.append(39);
        v0_1.append(", createTime=\'");
        v0_1.append(this.createTime);
        v0_1.append(39);
        v0_1.append(", lastShareTime=\'");
        v0_1.append(this.lastShareTime);
        v0_1.append(39);
        v0_1.append(", endTime=\'");
        v0_1.append(this.endTime);
        v0_1.append(39);
        v0_1.append(", imagePath=\'");
        v0_1.append(this.imagePath);
        v0_1.append(39);
        v0_1.append(", title=\'");
        v0_1.append(this.title);
        v0_1.append(39);
        v0_1.append(", lastShareTimeSelf=\'");
        v0_1.append(this.lastShareTimeSelf);
        v0_1.append(39);
        v0_1.append(", condition=\'");
        v0_1.append(this.condition);
        v0_1.append(39);
        v0_1.append(", status=");
        v0_1.append(this.status);
        v0_1.append(", isAutoTran=");
        v0_1.append(this.isAutoTran);
        v0_1.append(", isEffectiveTime=");
        v0_1.append(this.isEffectiveTime);
        v0_1.append(", effectiveTime=\'");
        v0_1.append(this.effectiveTime);
        v0_1.append(39);
        v0_1.append(", immediateExecute=\'");
        v0_1.append(this.immediateExecute);
        v0_1.append(39);
        v0_1.append(", coverPhone=\'");
        v0_1.append(this.coverPhone);
        v0_1.append(39);
        v0_1.append(", taskKey=\'");
        v0_1.append(this.taskKey);
        v0_1.append(39);
        v0_1.append(", taskType=\'");
        v0_1.append(this.taskType);
        v0_1.append(39);
        v0_1.append(", materialSource=\'");
        v0_1.append(this.materialSource);
        v0_1.append(39);
        v0_1.append(", userNum=");
        v0_1.append(this.userNum);
        v0_1.append(", num=");
        v0_1.append(this.num);
        v0_1.append(", startTime=\'");
        v0_1.append(this.startTime);
        v0_1.append(39);
        v0_1.append(", taskProgress=\'");
        v0_1.append(this.taskProgress);
        v0_1.append(39);
        v0_1.append(", taskStatus=\'");
        v0_1.append(this.taskStatus);
        v0_1.append(39);
        v0_1.append(", doStatus=\'");
        v0_1.append(this.doStatus);
        v0_1.append(39);
        v0_1.append(", taskTypeQ=\'");
        v0_1.append(this.taskTypeQ);
        v0_1.append(39);
        v0_1.append(", taskName=\'");
        v0_1.append(this.taskName);
        v0_1.append(39);
        v0_1.append(", materials=");
        v0_1.append(this.materials);
        v0_1.append(", salesCustomerInfo=");
        v0_1.append(this.salesCustomerInfo);
        v0_1.append(", searchType=");
        v0_1.append(this.searchType);
        v0_1.append(", posterUrls=");
        v0_1.append(this.posterUrls);
        v0_1.append(", finishTime=\'");
        v0_1.append(this.finishTime);
        v0_1.append(39);
        v0_1.append(", expandItem3=\'");
        v0_1.append(this.expandItem3);
        v0_1.append(39);
        v0_1.append(", expandItem2=\'");
        v0_1.append(this.expandItem2);
        v0_1.append(39);
        v0_1.append(125);
        return v0_1.toString();
    }
}
