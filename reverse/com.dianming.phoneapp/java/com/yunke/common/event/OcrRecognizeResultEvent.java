package com.yunke.common.event;
public class OcrRecognizeResultEvent implements s2.a {
    private String customerInfo;
    private String result;

    public OcrRecognizeResultEvent(String p1, String p2)
    {
        this.result = p1;
        this.customerInfo = p2;
        return;
    }

    public String getCustomerInfo()
    {
        return this.customerInfo;
    }

    public String getResult()
    {
        return this.result;
    }

    public void setCustomerInfo(String p1)
    {
        this.customerInfo = p1;
        return;
    }

    public void setResult(String p1)
    {
        this.result = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("OcrRecognizeResultEvent{result=\'");
        v0_1.append(this.result);
        v0_1.append(39);
        v0_1.append(", customerInfo=\'");
        v0_1.append(this.customerInfo);
        v0_1.append(39);
        v0_1.append(125);
        return v0_1.toString();
    }
}
