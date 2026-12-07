package com.yunke.common.net.request;
public class GetEnterpriseListBody implements com.yunke.common.net.request.Body {
    private String company_code;
    private String user_id;

    public GetEnterpriseListBody()
    {
        this.company_code = "";
        this.user_id = "";
        return;
    }

    public com.yunke.common.net.request.GetEnterpriseListBody getCode(String p1)
    {
        this.company_code = p1;
        if (android.text.TextUtils.isEmpty(p1)) {
            this.company_code = "";
        }
        return this;
    }

    public com.yunke.common.net.request.GetEnterpriseListBody getUid(String p1)
    {
        this.user_id = p1;
        if (android.text.TextUtils.isEmpty(p1)) {
            this.user_id = "";
        }
        return this;
    }
}
