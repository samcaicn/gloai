package com.yunke.aivoicerecorder.domain.model;
public final class CallAnalysis {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final java.util.List e;
    public final java.util.List f;
    public final java.util.List g;
    public final String h;
    public final boolean i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final java.util.List o;
    public final java.util.List p;
    public final java.util.List q;

    public CallAnalysis(String p17, String p18, String p19, String p20, java.util.List p21, java.util.List p22, java.util.List p23, String p24, boolean p25, String p26, String p27, String p28, String p29, String p30, java.util.List p31, java.util.List p32, java.util.List p33)
    {
        z4.j.f("intentLevel", p17);
        z4.j.f("intentAnalysis", p18);
        z4.j.f("riskLevel", p19);
        z4.j.f("riskAnalysis", p20);
        z4.j.f("kwPain", p21);
        z4.j.f("kwNeed", p22);
        z4.j.f("digest", p23);
        z4.j.f("persona", p24);
        z4.j.f("nextActions", p26);
        z4.j.f("risksOpportunities", p27);
        z4.j.f("loseWarnReason", p28);
        z4.j.f("loseWarnAnalysis", p29);
        z4.j.f("riskTopic", p30);
        z4.j.f("customerQuestions", p31);
        z4.j.f("staffQuestions", p32);
        z4.j.f("competitor", p33);
        com.yunke.aivoicerecorder.domain.model.CallAnalysis v0_16 = ;
v0_16.a = p17;
        v0_16.b = p18;
        v0_16.c = p19;
        v0_16.d = p20;
        v0_16.e = p21;
        v0_16.f = p22;
        v0_16.g = p23;
        v0_16.h = p24;
        v0_16.i = p25;
        v0_16.j = p26;
        v0_16.k = p27;
        v0_16.l = p28;
        v0_16.m = p29;
        v0_16.n = p30;
        v0_16.o = p31;
        v0_16.p = p32;
        v0_16.q = p33;
        return;
    }

    public synthetic CallAnalysis(String p26, String p27, String p28, String p29, java.util.List p30, java.util.List p31, java.util.List p32, String p33, boolean p34, String p35, String p36, String p37, String p38, String p39, java.util.List p40, java.util.List p41, java.util.List p42, int p43, kotlin.jvm.internal.DefaultConstructorMarker p44)
    {
        com.yunke.aivoicerecorder.domain.model.CallKv v1_4;
        if ((p43 & 1) == 0) {
            v1_4 = p26;
        } else {
            v1_4 = "无意向";
        }
        com.yunke.aivoicerecorder.domain.model.CallKv v2_5;
        if ((p43 & 2) == 0) {
            v2_5 = p27;
        } else {
            v2_5 = "本次沟通为内部产品需求研讨，无对外业务咨询及购买相关行为，无对应客户意向表达";
        }
        com.yunke.aivoicerecorder.domain.model.CallKv v3_0;
        if ((p43 & 4) == 0) {
            v3_0 = p28;
        } else {
            v3_0 = "低";
        }
        String v4_1;
        if ((p43 & 8) == 0) {
            v4_1 = p29;
        } else {
            v4_1 = "本次沟通为产品内部方案对齐会议，所有参与方目标完全一致，不存在未解决的堆积问题、消极情绪、竞品提及及互动衰减情况。";
        }
        String v5_1;
        if ((p43 & 16) == 0) {
            v5_1 = p30;
        } else {
            v5_1 = l4.n.s(new String[] {"重复开发", "点数测算", "多场景适配", "数据重复消耗"}));
        }
        java.util.List v6_2;
        if ((p43 & 32) == 0) {
            v6_2 = p31;
        } else {
            v6_2 = l4.n.s(new String[] {"录音状态标识", "关联客户标识", "提示词预设", "点数计费", "席位管理"}));
        }
        java.util.List v7_3;
        if ((p43 & 64) == 0) {
            v7_3 = p32;
        } else {
            v7_3 = l4.n.s(new com.yunke.aivoicerecorder.domain.model.CallKv[] {new com.yunke.aivoicerecorder.domain.model.CallKv("沟通背景", "产品团队针对智能录音机产品的落地方案进行专项沟通，对齐产品架构细节与后续开发路径。"), new com.yunke.aivoicerecorder.domain.model.CallKv("功能呈现设计", "明确录音状态需区分已分析、分析中两类标识，新增关联客户标识，优化首页排版将代办模块前置，删除冗余的硬件介绍入口。"), new com.yunke.aivoicerecorder.domain.model.CallKv("AI分析逻辑对齐", "确定会议纪要、转写能力复用现有AI分析模块的成熟提示词体系，仅针对会议场景补充专属自定义提示词，实现多场景录音的统一分析，不做重复开发。"), new com.yunke.aivoicerecorder.domain.model.CallKv("计费体系规划", "确定点数消耗规则，统一对接现有中台计费模块，支持企业批量采购席位分配和个人自主购买套餐两种模式，无需从零搭建新的计费后台。"), new com.yunke.aivoicerecorder.domain.model.CallKv("数据互通规则", "约定同一数据源的分析结果双向同步呈现，不会重复消耗点数，录音分析数据可直接对接现有沟通分析板块的存量能力，实现数据互通。")}));
        }
        String v8_6;
        if ((p43 & 128) == 0) {
            v8_6 = p33;
        } else {
            v8_6 = "本次沟通围绕智能录音分析产品的方案细节展开，沟通人员具备较强的产品架构思维，高度重视研发资源的高效利用，倾向于复用公司现有成熟中台能力，避免重复开发冗余逻辑，关注产品架构的兼容性和后续落地的成本控制，沟通过程逻辑清晰，所有讨论点均指向产品快速落地的实际目标。";
        }
        boolean v9_6;
        if ((p43 & 256) == 0) {
            v9_6 = p34;
        } else {
            v9_6 = 1;
        }
        String v10_6;
        if ((p43 & 512) == 0) {
            v10_6 = p35;
        } else {
            v10_6 = "按照本次对齐的方案，优先对接搜一哲等高危侧相关开发负责人，获取现有AI分析模块、计费中台的相关页面演示与接口文档，快速梳理出存量可复用的能力清单，输出产品开发脑图架构，核对点数消耗测算的合理性，完成基础产品原型的搭建工作。**重点优先落地复用现有成熟能力**，避免从零开发冗余系统，缩短产品研发周期。";
        }
        String v11_5;
        if ((p43 & 1024) == 0) {
            v11_5 = p36;
        } else {
            v11_5 = "潜在风险：若不同模块的接口对接出现兼容性问题，可能导致后续分析结果同步、点数计费逻辑出现异常；机会点：依托现有存量用户基础，该产品可以快速实现灰度试用，验证C端个人购买模式的可行性，在录音分析赛道快速抢占市场，依托关联客户、自动生成工作代办的差异化优势形成核心竞争力。";
        }
        String v12_3;
        if ((p43 & 2048) == 0) {
            v12_3 = p37;
        } else {
            v12_3 = "除了上述原因外其他的战败原因";
        }
        String v13_2;
        if ((p43 & 4096) == 0) {
            v13_2 = p38;
        } else {
            v13_2 = "客户因价格超出预期且提及竞品更便宜，对员工推荐的车型价格不满，最终表示需要考虑，未达成明确购买意向";
        }
        String v14_1;
        if ((p43 & 8192) == 0) {
            v14_1 = p39;
        } else {
            v14_1 = "本次沟通不涉及风险话题";
        }
        java.util.List v0_3;
        if ((p43 & 16384) == 0) {
            v0_3 = p40;
        } else {
            com.yunke.aivoicerecorder.domain.model.CallKv v15_8 = new com.yunke.aivoicerecorder.domain.model.CallQCard;
            v15_8(1, "价格问题", "你那个n17多少钱呢？", "这边的话呢有一台适合做网约车的续航530km，质保的话是5年500000km呢，把保险上牌这些全部下来的话，118000", "客户对车型价格存在疑问，希望了解具体费用", 1);
            v0_3 = l4.n.s(new com.yunke.aivoicerecorder.domain.model.CallQCard[] {v15_8, new com.yunke.aivoicerecorder.domain.model.CallQCard(1, "费用问题", "考个证要多少钱呢？", "考个证，大概1000块钱吧", "客户对考证费用存在疑问，希望了解具体金额", 1)}));
        }
        java.util.List v0_4;
        com.yunke.aivoicerecorder.domain.model.CallKv v27_3;
        if ((p43 & 32768) == 0) {
            v27_3 = v0_3;
            v0_4 = p41;
        } else {
            com.yunke.aivoicerecorder.domain.model.CallKv v15_2 = new com.yunke.aivoicerecorder.domain.model.CallQCard;
            v15_2(0, "需求确认问题", "你要上网约车吗？", "你跑网页车，是不是给别人证了？", "员工主动询问客户购车用途，以明确客户需求", 0, 32, 0);
            v27_3 = v0_3;
            v0_4 = l4.n.s(new com.yunke.aivoicerecorder.domain.model.CallQCard[] {v15_2, new com.yunke.aivoicerecorder.domain.model.CallQCard(0, "价格问题", "那你的预算是要多少钱的？", "步步高跑网约车更便宜，是不是？", "员工询问客户预算，以了解客户价格预期", 0, 32, 0)}));
        }
        String v38_1;
        String v34_3;
        String v39_1;
        String v40_1;
        boolean v35_1;
        com.yunke.aivoicerecorder.domain.model.CallKv v27_6;
        String v30_5;
        com.yunke.aivoicerecorder.domain.model.CallKv v28_5;
        java.util.List v33_3;
        String v41_1;
        String v36_1;
        com.yunke.aivoicerecorder.domain.model.CallAnalysis v26_7;
        String v37_1;
        String v31_5;
        java.util.List v42_1;
        com.yunke.aivoicerecorder.domain.model.CallKv v29_5;
        java.util.List v32_5;
        java.util.List v43_1;
        if ((p43 & 65536) == 0) {
            v41_1 = v27_3;
            v43_1 = p42;
            v42_1 = v0_4;
            v27_6 = v1_4;
            v28_5 = v2_5;
            v29_5 = v3_0;
            v30_5 = v4_1;
            v31_5 = v5_1;
            v26_7 = this;
            v32_5 = v6_2;
            v33_3 = v7_3;
            v34_3 = v8_6;
            v35_1 = v9_6;
            v36_1 = v10_6;
            v37_1 = v11_5;
            v38_1 = v12_3;
            v39_1 = v13_2;
            v40_1 = v14_1;
        } else {
            v42_1 = v0_4;
            v41_1 = v27_3;
            v31_5 = v5_1;
            v27_6 = v1_4;
            v43_1 = l4.n.s(new com.yunke.aivoicerecorder.domain.model.CallKv[] {new com.yunke.aivoicerecorder.domain.model.CallKv("竞品名称", "步步高步跑网约车"), new com.yunke.aivoicerecorder.domain.model.CallKv("竞争产品", "步步高步跑网约车"), new com.yunke.aivoicerecorder.domain.model.CallKv("竞品功能", "用于跑网约车"), new com.yunke.aivoicerecorder.domain.model.CallKv("优势劣势", "优势：价格更便宜；劣势：未提及"), new com.yunke.aivoicerecorder.domain.model.CallKv("竞品价格", "无明确价格表述")}));
            v30_5 = v4_1;
            v29_5 = v3_0;
            v28_5 = v2_5;
            v32_5 = v6_2;
            v33_3 = v7_3;
            v34_3 = v8_6;
            v35_1 = v9_6;
            v36_1 = v10_6;
            v37_1 = v11_5;
            v38_1 = v12_3;
            v39_1 = v13_2;
            v40_1 = v14_1;
            v26_7 = this;
        }
        v26_7(v27_6, v28_5, v29_5, v30_5, v31_5, v32_5, v33_3, v34_3, v35_1, v36_1, v37_1, v38_1, v39_1, v40_1, v41_1, v42_1, v43_1);
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.domain.model.CallAnalysis)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p5).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p5).b)) {
                        if (z4.j.a(this.c, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p5).c)) {
                            if (z4.j.a(this.d, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p5).d)) {
                                if (z4.j.a(this.e, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p5).e)) {
                                    if (z4.j.a(this.f, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p5).f)) {
                                        if (z4.j.a(this.g, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p5).g)) {
                                            if (z4.j.a(this.h, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p5).h)) {
                                                if (this.i == ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p5).i) {
                                                    if (z4.j.a(this.j, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p5).j)) {
                                                        if (z4.j.a(this.k, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p5).k)) {
                                                            if (z4.j.a(this.l, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p5).l)) {
                                                                if (z4.j.a(this.m, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p5).m)) {
                                                                    if (z4.j.a(this.n, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p5).n)) {
                                                                        if (z4.j.a(this.o, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p5).o)) {
                                                                            if (z4.j.a(this.p, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p5).p)) {
                                                                                if (z4.j.a(this.q, ((com.yunke.aivoicerecorder.domain.model.CallAnalysis) p5).q)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final int hashCode()
    {
        return (this.q.hashCode() + R.Z.e(this.p, R.Z.e(this.o, A.u.a(A.u.a(A.u.a(A.u.a(A.u.a(R.Z.c(A.u.a(R.Z.e(this.g, R.Z.e(this.f, R.Z.e(this.e, A.u.a(A.u.a(A.u.a((this.a.hashCode() * 31), 31, this.b), 31, this.c), 31, this.d), 31), 31), 31), 31, this.h), 31, this.i), 31, this.j), 31, this.k), 31, this.l), 31, this.m), 31, this.n), 31), 31));
    }

    public final String toString()
    {
        StringBuilder v0_1 = R.Z.t("CallAnalysis(intentLevel=", this.a, ", intentAnalysis=", this.b, ", riskLevel=");
        R.Z.w(v0_1, this.c, ", riskAnalysis=", this.d, ", kwPain=");
        v0_1.append(this.e);
        v0_1.append(", kwNeed=");
        v0_1.append(this.f);
        v0_1.append(", digest=");
        v0_1.append(this.g);
        v0_1.append(", persona=");
        v0_1.append(this.h);
        v0_1.append(", noQuestion=");
        v0_1.append(this.i);
        v0_1.append(", nextActions=");
        v0_1.append(this.j);
        v0_1.append(", risksOpportunities=");
        R.Z.w(v0_1, this.k, ", loseWarnReason=", this.l, ", loseWarnAnalysis=");
        R.Z.w(v0_1, this.m, ", riskTopic=", this.n, ", customerQuestions=");
        v0_1.append(this.o);
        v0_1.append(", staffQuestions=");
        v0_1.append(this.p);
        v0_1.append(", competitor=");
        v0_1.append(this.q);
        v0_1.append(")");
        return v0_1.toString();
    }
}
