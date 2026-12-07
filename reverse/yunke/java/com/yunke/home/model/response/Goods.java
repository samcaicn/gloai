package com.yunke.home.model.response;
public final class Goods implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final String check_time;
    private final com.yunke.home.model.response.GoodsExt ext;
    private final String goods_pic_raw;
    private final String goods_url;
    private final long id;
    private final int kind;
    private final String login_time;
    private final String name;
    private final int origin_price;
    private final int platform;
    private final String preview;
    private final int price;
    private final int script_type;
    private final int site_type;
    private final int status;
    private final String third_id;

    static Goods()
    {
        com.yunke.home.model.response.Goods.CREATOR = new com.yunke.home.model.response.Goods$Creator();
        return;
    }

    public Goods(long p2, String p4, int p5, int p6, String p7, String p8, String p9, int p10, int p11, int p12, int p13, int p14, String p15, String p16, String p17, com.yunke.home.model.response.GoodsExt p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "goods_pic_raw");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "goods_url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "preview");
        this.id = p2;
        this.name = p4;
        this.price = p5;
        this.origin_price = p6;
        this.goods_pic_raw = p7;
        this.goods_url = p8;
        this.preview = p9;
        this.kind = p10;
        this.platform = p11;
        this.script_type = p12;
        this.site_type = p13;
        this.status = p14;
        this.third_id = p15;
        this.check_time = p16;
        this.login_time = p17;
        this.ext = p18;
        return;
    }

    public synthetic Goods(long p22, String p24, int p25, int p26, String p27, String p28, String p29, int p30, int p31, int p32, int p33, int p34, String p35, String p36, String p37, com.yunke.home.model.response.GoodsExt p38, int p39, kotlin.jvm.internal.DefaultConstructorMarker p40)
    {
        int v8;
        if ((p39 & 8) == 0) {
            v8 = p26;
        } else {
            v8 = 0;
        }
        String v9;
        if ((p39 & 16) == 0) {
            v9 = p27;
        } else {
            v9 = "";
        }
        String v10;
        if ((p39 & 32) == 0) {
            v10 = p28;
        } else {
            v10 = "";
        }
        String v11;
        if ((p39 & 64) == 0) {
            v11 = p29;
        } else {
            v11 = "";
        }
        int v12;
        if ((p39 & 128) == 0) {
            v12 = p30;
        } else {
            v12 = 1;
        }
        int v13;
        if ((p39 & 256) == 0) {
            v13 = p31;
        } else {
            v13 = 0;
        }
        int v14;
        if ((p39 & 512) == 0) {
            v14 = p32;
        } else {
            v14 = 0;
        }
        int v15;
        if ((p39 & 1024) == 0) {
            v15 = p33;
        } else {
            v15 = 0;
        }
        int v16;
        if ((p39 & 2048) == 0) {
            v16 = p34;
        } else {
            v16 = 1;
        }
        String v17;
        if ((p39 & 4096) == 0) {
            v17 = p35;
        } else {
            v17 = 0;
        }
        String v18;
        if ((p39 & 8192) == 0) {
            v18 = p36;
        } else {
            v18 = 0;
        }
        String v19;
        if ((p39 & 16384) == 0) {
            v19 = p37;
        } else {
            v19 = 0;
        }
        com.yunke.home.model.response.GoodsExt v20;
        if ((p39 & 32768) == 0) {
            v20 = p38;
        } else {
            v20 = 0;
        }
        this(p22, p24, p25, v8, v9, v10, v11, v12, v13, v14, v15, v16, v17, v18, v19, v20);
        return;
    }

    public static synthetic com.yunke.home.model.response.Goods copy$default(com.yunke.home.model.response.Goods p19, long p20, String p22, int p23, int p24, String p25, String p26, String p27, int p28, int p29, int p30, int p31, int p32, String p33, String p34, String p35, com.yunke.home.model.response.GoodsExt p36, int p37, Object p38)
    {
        String v2_1;
        if ((p37 & 1) == 0) {
            v2_1 = p20;
        } else {
            v2_1 = p19.id;
        }
        String v4_1;
        if ((p37 & 2) == 0) {
            v4_1 = p22;
        } else {
            v4_1 = p19.name;
        }
        int v5_1;
        if ((p37 & 4) == 0) {
            v5_1 = p23;
        } else {
            v5_1 = p19.price;
        }
        int v6_1;
        if ((p37 & 8) == 0) {
            v6_1 = p24;
        } else {
            v6_1 = p19.origin_price;
        }
        String v7_1;
        if ((p37 & 16) == 0) {
            v7_1 = p25;
        } else {
            v7_1 = p19.goods_pic_raw;
        }
        String v8_1;
        if ((p37 & 32) == 0) {
            v8_1 = p26;
        } else {
            v8_1 = p19.goods_url;
        }
        String v9_1;
        if ((p37 & 64) == 0) {
            v9_1 = p27;
        } else {
            v9_1 = p19.preview;
        }
        int v10_1;
        if ((p37 & 128) == 0) {
            v10_1 = p28;
        } else {
            v10_1 = p19.kind;
        }
        int v11_1;
        if ((p37 & 256) == 0) {
            v11_1 = p29;
        } else {
            v11_1 = p19.platform;
        }
        int v12_1;
        if ((p37 & 512) == 0) {
            v12_1 = p30;
        } else {
            v12_1 = p19.script_type;
        }
        int v13_1;
        if ((p37 & 1024) == 0) {
            v13_1 = p31;
        } else {
            v13_1 = p19.site_type;
        }
        int v14_1;
        if ((p37 & 2048) == 0) {
            v14_1 = p32;
        } else {
            v14_1 = p19.status;
        }
        String v15_1;
        if ((p37 & 4096) == 0) {
            v15_1 = p33;
        } else {
            v15_1 = p19.third_id;
        }
        String v2_3;
        if ((p37 & 8192) == 0) {
            v2_3 = p34;
        } else {
            v2_3 = p19.check_time;
        }
        String v3_1;
        if ((p37 & 16384) == 0) {
            v3_1 = p35;
        } else {
            v3_1 = p19.login_time;
        }
        com.yunke.home.model.response.GoodsExt v37_1;
        if ((p37 & 32768) == 0) {
            v37_1 = p36;
        } else {
            v37_1 = p19.ext;
        }
        return p19.copy(v2_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v3_1, v37_1);
    }

    public final long component1()
    {
        return this.id;
    }

    public final int component10()
    {
        return this.script_type;
    }

    public final int component11()
    {
        return this.site_type;
    }

    public final int component12()
    {
        return this.status;
    }

    public final String component13()
    {
        return this.third_id;
    }

    public final String component14()
    {
        return this.check_time;
    }

    public final String component15()
    {
        return this.login_time;
    }

    public final com.yunke.home.model.response.GoodsExt component16()
    {
        return this.ext;
    }

    public final String component2()
    {
        return this.name;
    }

    public final int component3()
    {
        return this.price;
    }

    public final int component4()
    {
        return this.origin_price;
    }

    public final String component5()
    {
        return this.goods_pic_raw;
    }

    public final String component6()
    {
        return this.goods_url;
    }

    public final String component7()
    {
        return this.preview;
    }

    public final int component8()
    {
        return this.kind;
    }

    public final int component9()
    {
        return this.platform;
    }

    public final com.yunke.home.model.response.Goods copy(long p20, String p22, int p23, int p24, String p25, String p26, String p27, int p28, int p29, int p30, int p31, int p32, String p33, String p34, String p35, com.yunke.home.model.response.GoodsExt p36)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "goods_pic_raw");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "goods_url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "preview");
        return new com.yunke.home.model.response.Goods(p20, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, p36);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.home.model.response.Goods)) {
                if (this.id == ((com.yunke.home.model.response.Goods) p8).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.response.Goods) p8).name)) {
                        if (this.price == ((com.yunke.home.model.response.Goods) p8).price) {
                            if (this.origin_price == ((com.yunke.home.model.response.Goods) p8).origin_price) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.goods_pic_raw, ((com.yunke.home.model.response.Goods) p8).goods_pic_raw)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.goods_url, ((com.yunke.home.model.response.Goods) p8).goods_url)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.preview, ((com.yunke.home.model.response.Goods) p8).preview)) {
                                            if (this.kind == ((com.yunke.home.model.response.Goods) p8).kind) {
                                                if (this.platform == ((com.yunke.home.model.response.Goods) p8).platform) {
                                                    if (this.script_type == ((com.yunke.home.model.response.Goods) p8).script_type) {
                                                        if (this.site_type == ((com.yunke.home.model.response.Goods) p8).site_type) {
                                                            if (this.status == ((com.yunke.home.model.response.Goods) p8).status) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.third_id, ((com.yunke.home.model.response.Goods) p8).third_id)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.check_time, ((com.yunke.home.model.response.Goods) p8).check_time)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.login_time, ((com.yunke.home.model.response.Goods) p8).login_time)) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.ext, ((com.yunke.home.model.response.Goods) p8).ext)) {
                                                                                return 1;
                                                                            } else {
                                                                                return 0;
                                                                            }
                                                                        } else {
                                                                            return 0;
                                                                        }
                                                                    } else {
                                                                        return 0;
                                                                    }
                                                                } else {
                                                                    return 0;
                                                                }
                                                            } else {
                                                                return 0;
                                                            }
                                                        } else {
                                                            return 0;
                                                        }
                                                    } else {
                                                        return 0;
                                                    }
                                                } else {
                                                    return 0;
                                                }
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            return 0;
                                        }
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getCheck_time()
    {
        return this.check_time;
    }

    public final com.yunke.home.model.response.GoodsExt getExt()
    {
        return this.ext;
    }

    public final String getFirstPreviewUrl()
    {
        if (!kotlin.text.StringsKt__StringsKt.W(this.preview)) {
            String v8_3 = ((String) kotlin.collections.CollectionsKt___CollectionsKt.d0(kotlin.text.StringsKt__StringsKt.z0(this.preview, new String[] {"、"}), 0, 0, 6, 0)));
            if (v8_3 != null) {
                String v8_5 = kotlin.text.StringsKt__StringsKt.T0(v8_3).toString();
                if ((v8_5 != null) && (v8_5.length() > 0)) {
                    return v8_5;
                }
            }
            return 0;
        } else {
            if (kotlin.text.StringsKt__StringsKt.W(this.goods_pic_raw)) {
                return 0;
            } else {
                return this.goods_pic_raw;
            }
        }
    }

    public final String getGoods_pic_raw()
    {
        return this.goods_pic_raw;
    }

    public final String getGoods_url()
    {
        return this.goods_url;
    }

    public final long getId()
    {
        return this.id;
    }

    public final int getKind()
    {
        return this.kind;
    }

    public final String getLogin_time()
    {
        return this.login_time;
    }

    public final String getName()
    {
        return this.name;
    }

    public final int getOrigin_price()
    {
        return this.origin_price;
    }

    public final int getPlatform()
    {
        return this.platform;
    }

    public final String getPreview()
    {
        return this.preview;
    }

    public final int getPrice()
    {
        return this.price;
    }

    public final String getPriceDisplay()
    {
        String v4_3 = String.format("%.2f", java.util.Arrays.copyOf(new Object[] {Double.valueOf((((double) this.price) / 4636737291354636288))}), 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "format(...)");
        return v4_3;
    }

    public final int getScript_type()
    {
        return this.script_type;
    }

    public final int getSite_type()
    {
        return this.site_type;
    }

    public final int getStatus()
    {
        return this.status;
    }

    public final String getThird_id()
    {
        return this.third_id;
    }

    public int hashCode()
    {
        int v1_22;
        int v0_22 = (((((((((((((((((((((((Long.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.price)) * 31) + Integer.hashCode(this.origin_price)) * 31) + this.goods_pic_raw.hashCode()) * 31) + this.goods_url.hashCode()) * 31) + this.preview.hashCode()) * 31) + Integer.hashCode(this.kind)) * 31) + Integer.hashCode(this.platform)) * 31) + Integer.hashCode(this.script_type)) * 31) + Integer.hashCode(this.site_type)) * 31) + Integer.hashCode(this.status)) * 31);
        int v1_20 = this.third_id;
        int v2 = 0;
        if (v1_20 != 0) {
            v1_22 = v1_20.hashCode();
        } else {
            v1_22 = 0;
        }
        int v1_24;
        int v0_24 = ((v0_22 + v1_22) * 31);
        int v1_23 = this.check_time;
        if (v1_23 != 0) {
            v1_24 = v1_23.hashCode();
        } else {
            v1_24 = 0;
        }
        int v1_26;
        int v0_27 = ((v0_24 + v1_24) * 31);
        int v1_25 = this.login_time;
        if (v1_25 != 0) {
            v1_26 = v1_25.hashCode();
        } else {
            v1_26 = 0;
        }
        int v0_30 = ((v0_27 + v1_26) * 31);
        com.yunke.home.model.response.GoodsExt v3_1 = this.ext;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_30 + v2);
    }

    public String toString()
    {
        String v1_0 = this.id;
        String v3 = this.name;
        int v4 = this.price;
        int v5 = this.origin_price;
        String v6 = this.goods_pic_raw;
        String v7 = this.goods_url;
        String v8 = this.preview;
        int v9 = this.kind;
        int v10 = this.platform;
        int v11 = this.script_type;
        int v12 = this.site_type;
        int v13 = this.status;
        String v14 = this.third_id;
        String v16 = this.check_time;
        String v15_1 = this.login_time;
        com.yunke.home.model.response.GoodsExt v18_1 = this.ext;
        String v0_3 = new StringBuilder();
        String v17 = v15_1;
        v0_3.append("Goods(id=");
        v0_3.append(v1_0);
        v0_3.append(", name=");
        v0_3.append(v3);
        v0_3.append(", price=");
        v0_3.append(v4);
        v0_3.append(", origin_price=");
        v0_3.append(v5);
        v0_3.append(", goods_pic_raw=");
        v0_3.append(v6);
        v0_3.append(", goods_url=");
        v0_3.append(v7);
        v0_3.append(", preview=");
        v0_3.append(v8);
        v0_3.append(", kind=");
        v0_3.append(v9);
        v0_3.append(", platform=");
        v0_3.append(v10);
        v0_3.append(", script_type=");
        v0_3.append(v11);
        v0_3.append(", site_type=");
        v0_3.append(v12);
        v0_3.append(", status=");
        v0_3.append(v13);
        v0_3.append(", third_id=");
        v0_3.append(v14);
        v0_3.append(", check_time=");
        v0_3.append(v16);
        v0_3.append(", login_time=");
        v0_3.append(v17);
        v0_3.append(", ext=");
        v0_3.append(v18_1);
        v0_3.append(")");
        return v0_3.toString();
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "out");
        p3.writeLong(this.id);
        p3.writeString(this.name);
        p3.writeInt(this.price);
        p3.writeInt(this.origin_price);
        p3.writeString(this.goods_pic_raw);
        p3.writeString(this.goods_url);
        p3.writeString(this.preview);
        p3.writeInt(this.kind);
        p3.writeInt(this.platform);
        p3.writeInt(this.script_type);
        p3.writeInt(this.site_type);
        p3.writeInt(this.status);
        p3.writeString(this.third_id);
        p3.writeString(this.check_time);
        p3.writeString(this.login_time);
        int v2_1 = this.ext;
        if (v2_1 != 0) {
            p3.writeInt(1);
            v2_1.writeToParcel(p3, p4);
            return;
        } else {
            p3.writeInt(0);
            return;
        }
    }
}
