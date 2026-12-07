package com.yunke.common.net.entity;
public class TaskMassTextingLocalityEntity implements x2.b {
    private int allNumber;
    private String condition;
    private String content;
    private int divideIntoSeveralBatches;
    private int endIndex;
    private int firstStart;
    private boolean hasImgOrVideo;
    public boolean isBatch;
    private String isCondition;
    private boolean isFirstImgAndVideo;
    public boolean isRefreshTitle;
    private boolean isShield;
    private int numberOfPeoplePerBatch;
    private int searchType;
    private int taskKey;
    private int type;

    public TaskMassTextingLocalityEntity()
    {
        this.isRefreshTitle = 1;
        return;
    }

    public int getAllNumber()
    {
        return this.allNumber;
    }

    public String getCondition()
    {
        return this.condition;
    }

    public String getContent()
    {
        return this.content;
    }

    public int getDivideIntoSeveralBatches()
    {
        return this.divideIntoSeveralBatches;
    }

    public int getEndIndex()
    {
        return this.endIndex;
    }

    public int getFirstStart()
    {
        return this.firstStart;
    }

    public String getIsCondition()
    {
        return this.isCondition;
    }

    public int getNumberOfPeoplePerBatch()
    {
        return this.numberOfPeoplePerBatch;
    }

    public int getSearchType()
    {
        return this.searchType;
    }

    public int getTaskKey()
    {
        return this.taskKey;
    }

    public int getType()
    {
        return this.type;
    }

    public boolean isBatch()
    {
        return this.isBatch;
    }

    public boolean isFirstImgAndVideo()
    {
        return this.isFirstImgAndVideo;
    }

    public boolean isHasImgOrVideo()
    {
        return this.hasImgOrVideo;
    }

    public boolean isRefreshTitle()
    {
        return this.isRefreshTitle;
    }

    public boolean isShield()
    {
        return this.isShield;
    }

    public void setAllNumber(int p1)
    {
        this.allNumber = p1;
        return;
    }

    public void setBatch(boolean p1)
    {
        this.isBatch = p1;
        return;
    }

    public void setCondition(String p1)
    {
        this.condition = p1;
        return;
    }

    public void setContent(String p1)
    {
        this.content = p1;
        return;
    }

    public void setDivideIntoSeveralBatches(int p1)
    {
        this.divideIntoSeveralBatches = p1;
        return;
    }

    public void setEndIndex(int p1)
    {
        this.endIndex = p1;
        return;
    }

    public void setFirstImgAndVideo(boolean p1)
    {
        this.isFirstImgAndVideo = p1;
        return;
    }

    public void setFirstStart(int p1)
    {
        this.firstStart = p1;
        return;
    }

    public void setHasImgOrVideo(boolean p1)
    {
        this.hasImgOrVideo = p1;
        return;
    }

    public void setIsCondition(String p1)
    {
        this.isCondition = p1;
        return;
    }

    public void setNumberOfPeoplePerBatch(int p1)
    {
        this.numberOfPeoplePerBatch = p1;
        return;
    }

    public void setRefreshTitle(boolean p1)
    {
        this.isRefreshTitle = p1;
        return;
    }

    public void setSearchType(int p1)
    {
        this.searchType = p1;
        return;
    }

    public void setShield(boolean p1)
    {
        this.isShield = p1;
        return;
    }

    public void setTaskKey(int p1)
    {
        this.taskKey = p1;
        return;
    }

    public void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("TaskMassTextingLocalityEntity{content=\'");
        v0_1.append(this.content);
        v0_1.append(39);
        v0_1.append(", taskKey=");
        v0_1.append(this.taskKey);
        v0_1.append(", condition=\'");
        v0_1.append(this.condition);
        v0_1.append(39);
        v0_1.append(", isCondition=\'");
        v0_1.append(this.isCondition);
        v0_1.append(39);
        v0_1.append(", type=");
        v0_1.append(this.type);
        v0_1.append(", searchType=");
        v0_1.append(this.searchType);
        v0_1.append(", isShield=");
        v0_1.append(this.isShield);
        v0_1.append(", isFirstImgAndVideo=");
        v0_1.append(this.isFirstImgAndVideo);
        v0_1.append(", hasImgOrVideo=");
        v0_1.append(this.hasImgOrVideo);
        v0_1.append(", numberOfPeoplePerBatch=");
        v0_1.append(this.numberOfPeoplePerBatch);
        v0_1.append(", divideIntoSeveralBatches=");
        v0_1.append(this.divideIntoSeveralBatches);
        v0_1.append(", allNumber=");
        v0_1.append(this.allNumber);
        v0_1.append(", firstStart=");
        v0_1.append(this.firstStart);
        v0_1.append(", endIndex=");
        v0_1.append(this.endIndex);
        v0_1.append(", isBatch=");
        v0_1.append(this.isBatch);
        v0_1.append(125);
        return v0_1.toString();
    }
}
