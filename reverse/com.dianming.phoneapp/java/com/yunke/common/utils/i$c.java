package com.yunke.common.utils;
 class i$c extends org.xml.sax.helpers.DefaultHandler {
    private String a;

    private i$c()
    {
        this.a = "";
        return;
    }

    synthetic i$c(com.yunke.common.utils.j p1)
    {
        return;
    }

    void a(android.content.Context p2, String p3)
    {
        try {
            java.io.InputStream v0 = p2.getAssets().open(p3);
            android.util.Xml.parse(v0, android.util.Xml$Encoding.UTF_8, this);
        } catch (java.io.IOException) {
            if (v0 == null) {
                return;
            } else {
                v0.close();
                return;
            }
        } catch (java.io.IOException) {
            if (v0 == null) {
                return;
            } else {
            }
        } catch (java.io.IOException) {
            return;
        } catch (Throwable v2_3) {
            try {
                if (v0 != null) {
                    v0.close();
                }
            } catch (java.io.IOException) {
            }
            throw v2_3;
        }
        if (v0 == null) {
            return;
        } else {
            v0.close();
            return;
        }
    }

    public void startElement(String p2, String p3, String p4, org.xml.sax.Attributes p5)
    {
        if (!p3.equals("Catalog")) {
            if (p3.equals("Emoticon")) {
                String v3_1 = p5.getValue(p2, "Tag");
                java.util.List v2_1 = p5.getValue(p2, "File");
                StringBuilder v5_2 = new StringBuilder();
                v5_2.append("emoji/");
                v5_2.append(this.a);
                v5_2.append("/");
                v5_2.append(v2_1);
                com.yunke.common.utils.i$b v4_4 = new com.yunke.common.utils.i$b(v3_1, v5_2.toString());
                com.yunke.common.utils.i.b().put(v4_4.a, v4_4);
                if (this.a.equals("emoji/default")) {
                    com.yunke.common.utils.i.a().add(v4_4);
                }
            }
            return;
        } else {
            this.a = p5.getValue(p2, "Title");
            return;
        }
    }
}
