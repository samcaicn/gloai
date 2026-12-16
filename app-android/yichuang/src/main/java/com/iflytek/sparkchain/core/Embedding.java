package com.iflytek.sparkchain.core;

import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class Embedding {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public class EmbeddingOutputImpl implements EmbeddingOutput {
        public int errCode;
        public String errMsg;
        public String raw;
        public ArrayList<Float> resultArray;
        public String sid;

        public EmbeddingOutputImpl() {
        }

        @Override // com.iflytek.sparkchain.core.EmbeddingOutput
        public int getErrCode() {
            return this.errCode;
        }

        @Override // com.iflytek.sparkchain.core.EmbeddingOutput
        public String getErrMsg() {
            return this.errMsg;
        }

        @Override // com.iflytek.sparkchain.core.EmbeddingOutput
        public String getRaw() {
            return this.raw;
        }

        @Override // com.iflytek.sparkchain.core.EmbeddingOutput
        public ArrayList<Float> getResultArray() {
            return this.resultArray;
        }

        @Override // com.iflytek.sparkchain.core.EmbeddingOutput
        public String getSid() {
            return this.sid;
        }

        public void setErrCode(int i) {
            this.errCode = i;
        }

        public void setErrMsg(String str) {
            this.errMsg = str;
        }

        public void setRaw(String str) {
            this.raw = str;
        }

        public void setResultArray(ArrayList<Float> arrayList) {
            this.resultArray = arrayList;
        }

        public void setSid(String str) {
            this.sid = str;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class b {
        private static final Embedding a = new Embedding();
    }

    private Embedding() {
    }

    public static Embedding getInst() {
        return b.a;
    }

    public EmbeddingOutput embedding(String str, String str2) {
        return embedding(str, str2, null);
    }

    public EmbeddingOutput embedding(String str, String str2, String str3) {
        if (str == null) {
            EmbeddingOutputImpl embeddingOutputImpl = new EmbeddingOutputImpl();
            embeddingOutputImpl.setErrCode(18501);
            embeddingOutputImpl.setErrMsg("input is null object");
        }
        return runEmbedding(str, str2, str3);
    }

    public native EmbeddingOutput runEmbedding(String str, String str2, String str3);
}
