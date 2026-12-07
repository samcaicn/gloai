package com.yunke.common.net.entity;
public class MaterialMsgsEntity implements x2.b {
    private String choose_dataset_id;
    private String content;
    private String count;
    private String cover;
    private String desc;
    private String document_id;
    private String errorMsg;
    private String fileId;
    private String fileName;
    private String fileSize;
    private String id;
    private boolean isError;
    private boolean isSelected;
    private String localFilePath;
    private String title;
    private String type;

    public MaterialMsgsEntity()
    {
        this.isError = 0;
        this.errorMsg = "";
        return;
    }

    public int getChooseSizeFromMaterial()
    {
        if (this.getPics() != null) {
            return this.getPics().size();
        } else {
            return 0;
        }
    }

    public String getChoose_dataset_id()
    {
        return this.choose_dataset_id;
    }

    public String getContent()
    {
        return this.content;
    }

    public String getCount()
    {
        return this.count;
    }

    public String getCover()
    {
        return this.cover;
    }

    public String getDesc()
    {
        return this.desc;
    }

    public String getDocument_id()
    {
        return this.document_id;
    }

    public String getErrorMsg()
    {
        return this.errorMsg;
    }

    public String getFileId()
    {
        return this.fileId;
    }

    public String getFileName()
    {
        return this.fileName;
    }

    public String getFileSize()
    {
        return this.fileSize;
    }

    public String getFirstVideoUrl()
    {
        String v0_0 = this.getPics();
        if ((v0_0 == null) || (v0_0.size() <= 0)) {
            return "";
        } else {
            return ((String) v0_0.get(0));
        }
    }

    public String getId()
    {
        return this.id;
    }

    public String getLocalFilePath()
    {
        return this.localFilePath;
    }

    public java.util.List getPics()
    {
        if (android.text.TextUtils.isEmpty(this.content)) {
            return new java.util.LinkedList();
        } else {
            return java.util.Arrays.asList(this.content.split(","));
        }
    }

    public String getTitle()
    {
        return this.title;
    }

    public String getType()
    {
        return this.type;
    }

    public boolean isError()
    {
        return this.isError;
    }

    public boolean isSelected()
    {
        return this.isSelected;
    }

    public void setChoose_dataset_id(String p1)
    {
        this.choose_dataset_id = p1;
        return;
    }

    public void setContent(String p1)
    {
        this.content = p1;
        return;
    }

    public void setCount(String p1)
    {
        this.count = p1;
        return;
    }

    public void setCover(String p1)
    {
        this.cover = p1;
        return;
    }

    public void setDesc(String p1)
    {
        this.desc = p1;
        return;
    }

    public void setDocument_id(String p1)
    {
        this.document_id = p1;
        return;
    }

    public void setError(boolean p1)
    {
        this.isError = p1;
        return;
    }

    public void setErrorMsg(String p1)
    {
        this.errorMsg = p1;
        return;
    }

    public void setFileId(String p1)
    {
        this.fileId = p1;
        return;
    }

    public void setFileName(String p1)
    {
        this.fileName = p1;
        return;
    }

    public void setFileSize(String p1)
    {
        this.fileSize = p1;
        return;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public void setLocalFilePath(String p1)
    {
        this.localFilePath = p1;
        return;
    }

    public void setSelected(boolean p1)
    {
        this.isSelected = p1;
        return;
    }

    public void setTitle(String p1)
    {
        this.title = p1;
        return;
    }

    public void setType(String p1)
    {
        this.type = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("MaterialMsgsEntity{id=\'");
        v0_1.append(this.id);
        v0_1.append(39);
        v0_1.append(", type=\'");
        v0_1.append(this.type);
        v0_1.append(39);
        v0_1.append(", title=\'");
        v0_1.append(this.title);
        v0_1.append(39);
        v0_1.append(", cover=\'");
        v0_1.append(this.cover);
        v0_1.append(39);
        v0_1.append(", content=\'");
        v0_1.append(this.content);
        v0_1.append(39);
        v0_1.append(", desc=\'");
        v0_1.append(this.desc);
        v0_1.append(39);
        v0_1.append(", fileName=\'");
        v0_1.append(this.fileName);
        v0_1.append(39);
        v0_1.append(", count=\'");
        v0_1.append(this.count);
        v0_1.append(39);
        v0_1.append(125);
        return v0_1.toString();
    }
}
