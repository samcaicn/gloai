package com.yunke.helper.ui;
public final class WindowLatestTask extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int d = 8;
    private com.yunke.helper.ui.databinding.WindowLatestTaskBinding a;
    private com.yunke.common.net.entity.TaskEntity b;
    private android.content.Context c;

    static WindowLatestTask()
    {
        return;
    }

    public WindowLatestTask(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.c = p2;
        super.k(p2);
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.WindowLatestTask p0, android.view.View p1)
    {
        com.yunke.helper.ui.WindowLatestTask.n(p0, p1);
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.WindowLatestTask p0, android.view.View p1)
    {
        com.yunke.helper.ui.WindowLatestTask.o(p0, p1);
        return;
    }

    public static final synthetic void d(com.yunke.helper.ui.WindowLatestTask p0)
    {
        p0.j();
        return;
    }

    public static final synthetic void e(com.yunke.helper.ui.WindowLatestTask p0, String p1)
    {
        p0.l(p1);
        return;
    }

    public static final synthetic void f(com.yunke.helper.ui.WindowLatestTask p0, int p1)
    {
        super.setVisibility(p1);
        return;
    }

    private final void g(com.yunke.common.net.entity.TaskEntity p11)
    {
        android.widget.TextView v0_0 = p11.getType();
        android.widget.ImageView v5 = 0;
        if (v0_0 == 1) {
            if (android.text.TextUtils.isEmpty(p11.getContent())) {
                if ((!kotlin.jvm.internal.Intrinsics.areEqual("3", p11.getIsCondition())) || ((p11.getBulkFriends() == null) || (android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.BulkFriendsEntity) p11.getBulkFriends().get(0)).getContent())))) {
                    kotlin.Unit v11_10 = this.a;
                    if (v11_10 != null) {
                        v5 = v11_10;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v5.tvTaskTitle.setVisibility(8);
                } else {
                    android.widget.TextView v0_76 = this.a;
                    if (v0_76 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_76 = 0;
                    }
                    v0_76.tvTaskTitle.setVisibility(0);
                    android.widget.TextView v0_95 = this.a;
                    if (v0_95 != null) {
                        v5 = v0_95;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v5.tvTaskTitle.setText(((com.yunke.common.net.entity.BulkFriendsEntity) p11.getBulkFriends().get(0)).getContent());
                }
            } else {
                android.widget.TextView v0_128 = this.a;
                if (v0_128 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_128 = 0;
                }
                v0_128.tvTaskTitle.setVisibility(0);
                android.widget.TextView v0_150 = this.a;
                if (v0_150 != null) {
                    v5 = v0_150;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v5.tvTaskTitle.setText(p11.getContent());
            }
            return;
        } else {
            if (v0_0 != 2) {
                if (v0_0 == 3) {
                    if (android.text.TextUtils.isEmpty(p11.getRemark())) {
                        if ((!kotlin.jvm.internal.Intrinsics.areEqual("3", p11.getIsCondition())) || ((p11.getBulkFriends() == null) || (android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.BulkFriendsEntity) p11.getBulkFriends().get(0)).getRemark())))) {
                            android.widget.TextView v0_3 = this.a;
                            if (v0_3 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v0_3 = 0;
                            }
                            v0_3.tvTaskTitle.setVisibility(8);
                        } else {
                            android.widget.TextView v0_5 = this.a;
                            if (v0_5 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v0_5 = 0;
                            }
                            v0_5.tvTaskTitle.setVisibility(0);
                            android.widget.TextView v0_7 = this.a;
                            if (v0_7 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v0_7 = 0;
                            }
                            v0_7.tvTaskTitle.setText(((com.yunke.common.net.entity.BulkFriendsEntity) p11.getBulkFriends().get(0)).getRemark());
                        }
                    } else {
                        android.widget.TextView v0_10 = this.a;
                        if (v0_10 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v0_10 = 0;
                        }
                        v0_10.tvTaskTitle.setVisibility(0);
                        android.widget.TextView v0_12 = this.a;
                        if (v0_12 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v0_12 = 0;
                        }
                        v0_12.tvTaskTitle.setText(p11.getRemark());
                    }
                    if ((!kotlin.jvm.internal.Intrinsics.areEqual("3", p11.getIsCondition())) || ((p11.getBulkFriends() == null) || ((((com.yunke.common.net.entity.BulkFriendsEntity) p11.getBulkFriends().get(0)).getUrls() == null) || (((com.yunke.common.net.entity.BulkFriendsEntity) p11.getBulkFriends().get(0)).getUrls().size() <= 0)))) {
                        android.widget.TextView v0_27 = p11.getVideoUrl();
                    } else {
                        v0_27 = ((String) ((com.yunke.common.net.entity.BulkFriendsEntity) p11.getBulkFriends().get(0)).getUrls().get(0));
                    }
                    if (android.text.TextUtils.isEmpty(v0_27)) {
                        kotlin.Unit v11_1 = this.a;
                        if (v11_1 != null) {
                            v5 = v11_1;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v5.clVideo.setVisibility(8);
                    } else {
                        android.widget.TextView v0_35 = this.a;
                        if (v0_35 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v0_35 = 0;
                        }
                        kotlin.Unit v11_3;
                        v0_35.clVideo.setVisibility(this.getVisibility());
                        android.widget.TextView v0_40 = com.bumptech.glide.b.F(this.c).X(((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().D(1000000)).i()).x(int v9)).x0(2131231034)));
                        if ((!kotlin.jvm.internal.Intrinsics.areEqual("3", p11.getIsCondition())) || ((p11.getBulkFriends() == null) || ((((com.yunke.common.net.entity.BulkFriendsEntity) p11.getBulkFriends().get(0)).getUrls() == null) || (((com.yunke.common.net.entity.BulkFriendsEntity) p11.getBulkFriends().get(0)).getUrls().size() <= 0)))) {
                            v11_3 = p11.getVideoUrl();
                        } else {
                            v11_3 = ((String) ((com.yunke.common.net.entity.BulkFriendsEntity) p11.getBulkFriends().get(0)).getUrls().get(0));
                        }
                        kotlin.Unit v11_9 = v0_40.O(v11_3);
                        android.widget.TextView v0_43 = this.a;
                        if (v0_43 != null) {
                            v5 = v0_43;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v11_9.p1(v5.ivVideo);
                    }
                    return;
                } else {
                    if (v0_0 == 4) {
                        android.widget.TextView v0_46 = this.a;
                        if (v0_46 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v0_46 = 0;
                        }
                        v0_46.clLink.setVisibility(this.getVisibility());
                        if (android.text.TextUtils.isEmpty(p11.getTitle())) {
                            android.widget.TextView v0_50 = this.a;
                            if (v0_50 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v0_50 = 0;
                            }
                            v0_50.tvLinkContent.setVisibility(8);
                        } else {
                            android.widget.TextView v0_53 = this.a;
                            if (v0_53 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v0_53 = 0;
                            }
                            v0_53.tvLinkContent.setVisibility(this.getVisibility());
                            android.widget.TextView v0_55 = this.a;
                            if (v0_55 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v0_55 = 0;
                            }
                            v0_55.tvLinkContent.setText(p11.getTitle());
                        }
                        if (android.text.TextUtils.isEmpty(p11.getImagePath())) {
                            android.widget.TextView v0_60 = this.a;
                            if (v0_60 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v0_60 = 0;
                            }
                            v0_60.ivLinkThumb.setVisibility(8);
                        } else {
                            android.widget.TextView v0_62 = this.a;
                            if (v0_62 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v0_62 = 0;
                            }
                            v0_62.ivLinkThumb.setVisibility(this.getVisibility());
                            android.widget.TextView v0_67 = com.bumptech.glide.b.F(this.c).X(((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().i()).x(2131231034)).x0(2131231034))).O(p11.getImagePath());
                            String v1_42 = this.a;
                            if (v1_42 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v1_42 = 0;
                            }
                            v0_67.p1(v1_42.ivLinkThumb);
                        }
                        if (android.text.TextUtils.isEmpty(p11.getRemark())) {
                            kotlin.Unit v11_11 = this.a;
                            if (v11_11 != null) {
                                v5 = v11_11;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v5.tvTaskTitle.setVisibility(8);
                        } else {
                            android.widget.TextView v0_70 = this.a;
                            if (v0_70 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v0_70 = 0;
                            }
                            v0_70.tvTaskTitle.setVisibility(0);
                            android.widget.TextView v0_72 = this.a;
                            if (v0_72 != null) {
                                v5 = v0_72;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v5.tvTaskTitle.setText(p11.getRemark());
                        }
                        return;
                    } else {
                        if (v0_0 == 5) {
                            android.widget.TextView v0_74 = this.a;
                            if (v0_74 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v0_74 = 0;
                            }
                            v0_74.clLink.setVisibility(this.getVisibility());
                            if (android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.BulkFriendsEntity) p11.getBulkFriends().get(0)).getLabel())) {
                                android.widget.TextView v0_82 = this.a;
                                if (v0_82 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v0_82 = 0;
                                }
                                v0_82.tvLinkContent.setVisibility(8);
                                android.widget.TextView v0_84 = this.a;
                                if (v0_84 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v0_84 = 0;
                                }
                                v0_84.ivLinkThumb.setVisibility(8);
                            } else {
                                android.widget.TextView v0_86 = this.a;
                                if (v0_86 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v0_86 = 0;
                                }
                                v0_86.tvLinkContent.setVisibility(this.getVisibility());
                                android.widget.TextView v0_88 = this.a;
                                if (v0_88 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v0_88 = 0;
                                }
                                v0_88.tvLinkContent.setText(((com.yunke.common.net.entity.BulkFriendsEntity) p11.getBulkFriends().get(0)).getLabel());
                                android.widget.TextView v0_91 = this.a;
                                if (v0_91 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v0_91 = 0;
                                }
                                v0_91.ivLinkThumb.setVisibility(this.getVisibility());
                                android.widget.TextView v0_93 = this.a;
                                if (v0_93 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v0_93 = 0;
                                }
                                v0_93.ivLinkThumb.setImageResource(2131232500);
                            }
                            if (android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.BulkFriendsEntity) p11.getBulkFriends().get(0)).getRemark())) {
                                kotlin.Unit v11_15 = this.a;
                                if (v11_15 != null) {
                                    v5 = v11_15;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                }
                                v5.tvTaskTitle.setVisibility(8);
                            } else {
                                android.widget.TextView v0_101 = this.a;
                                if (v0_101 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v0_101 = 0;
                                }
                                v0_101.tvTaskTitle.setVisibility(0);
                                android.widget.TextView v0_103 = this.a;
                                if (v0_103 != null) {
                                    v5 = v0_103;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                }
                                v5.tvTaskTitle.setText(((com.yunke.common.net.entity.BulkFriendsEntity) p11.getBulkFriends().get(0)).getRemark());
                            }
                            return;
                        } else {
                            if (v0_0 == 8) {
                                android.widget.TextView v0_105 = this.a;
                                if (v0_105 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v0_105 = 0;
                                }
                                v0_105.clLink.setVisibility(this.getVisibility());
                                if (android.text.TextUtils.isEmpty(p11.getTitle())) {
                                    android.widget.TextView v0_110 = this.a;
                                    if (v0_110 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v0_110 = 0;
                                    }
                                    v0_110.tvLinkContent.setVisibility(8);
                                } else {
                                    android.widget.TextView v0_112 = this.a;
                                    if (v0_112 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v0_112 = 0;
                                    }
                                    v0_112.tvLinkContent.setVisibility(this.getVisibility());
                                    android.widget.TextView v0_114 = this.a;
                                    if (v0_114 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v0_114 = 0;
                                    }
                                    v0_114.tvLinkContent.setText(p11.getTitle());
                                }
                                if (android.text.TextUtils.isEmpty(p11.getImagePath())) {
                                    android.widget.TextView v0_118 = this.a;
                                    if (v0_118 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v0_118 = 0;
                                    }
                                    v0_118.ivLinkThumb.setVisibility(8);
                                } else {
                                    android.widget.TextView v0_120 = this.a;
                                    if (v0_120 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v0_120 = 0;
                                    }
                                    v0_120.ivLinkThumb.setVisibility(this.getVisibility());
                                    android.widget.TextView v0_125 = com.bumptech.glide.b.F(this.c).X(((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().i()).x(2131231034)).x0(2131231034))).O(p11.getImagePath());
                                    String v1_65 = this.a;
                                    if (v1_65 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v1_65 = 0;
                                    }
                                    v0_125.p1(v1_65.ivLinkThumb);
                                }
                                if (android.text.TextUtils.isEmpty(p11.getRemark())) {
                                    kotlin.Unit v11_25 = this.a;
                                    if (v11_25 != null) {
                                        v5 = v11_25;
                                    } else {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    }
                                    v5.tvTaskTitle.setVisibility(8);
                                } else {
                                    android.widget.TextView v0_129 = this.a;
                                    if (v0_129 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v0_129 = 0;
                                    }
                                    v0_129.tvTaskTitle.setVisibility(0);
                                    android.widget.TextView v0_131 = this.a;
                                    if (v0_131 != null) {
                                        v5 = v0_131;
                                    } else {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    }
                                    v5.tvTaskTitle.setText(p11.getRemark());
                                }
                                return;
                            } else {
                                if (v0_0 != 9) {
                                    return;
                                }
                            }
                        }
                    }
                }
            }
            if (android.text.TextUtils.isEmpty(p11.getRemark())) {
                if ((!kotlin.jvm.internal.Intrinsics.areEqual("3", p11.getIsCondition())) || ((p11.getBulkFriends() == null) || (android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.BulkFriendsEntity) p11.getBulkFriends().get(0)).getRemark())))) {
                    android.widget.TextView v0_144 = this.a;
                    if (v0_144 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_144 = 0;
                    }
                    v0_144.tvTaskTitle.setVisibility(8);
                } else {
                    android.widget.TextView v0_146 = this.a;
                    if (v0_146 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_146 = 0;
                    }
                    v0_146.tvTaskTitle.setVisibility(0);
                    android.widget.TextView v0_148 = this.a;
                    if (v0_148 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_148 = 0;
                    }
                    v0_148.tvTaskTitle.setText(((com.yunke.common.net.entity.BulkFriendsEntity) p11.getBulkFriends().get(0)).getRemark());
                }
            } else {
                android.widget.TextView v0_151 = this.a;
                if (v0_151 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_151 = 0;
                }
                v0_151.tvTaskTitle.setVisibility(0);
                android.widget.TextView v0_153 = this.a;
                if (v0_153 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_153 = 0;
                }
                v0_153.tvTaskTitle.setText(p11.getRemark());
            }
            if (p11.getType() != 2) {
                if (p11.getType() == 9) {
                    if ((p11.getPosters() == null) || (p11.getPosters().size() <= 0)) {
                        kotlin.Unit v11_28 = this.a;
                        if (v11_28 != null) {
                            v5 = v11_28;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v5.ivImgs.setVisibility(8);
                    } else {
                        android.widget.TextView v0_160 = this.a;
                        if (v0_160 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v0_160 = 0;
                        }
                        v0_160.ivImgs.setVisibility(this.getVisibility());
                        android.widget.TextView v0_163 = this.a;
                        if (v0_163 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v0_163 = 0;
                        }
                        v0_163.ivImgs.b();
                        android.widget.TextView v0_166 = new java.util.ArrayList();
                        kotlin.Unit v11_31 = p11.getPosters().iterator();
                        while (v11_31.hasNext()) {
                            String v1_70 = ((com.yunke.common.net.entity.TaskPostersEntity) v11_31.next());
                            if (v1_70.getAliossUrl() != null) {
                                v0_166.add(v1_70.getAliossUrl());
                            }
                        }
                        kotlin.Unit v11_33 = this.a;
                        if (v11_33 != null) {
                            v5 = v11_33;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v5.ivImgs.setImages(v0_166);
                    }
                }
            } else {
                if ((p11.getPics() == null) || (p11.getPics().size() <= 0)) {
                    if ((!kotlin.jvm.internal.Intrinsics.areEqual("3", p11.getIsCondition())) || ((p11.getBulkFriends() == null) || ((((com.yunke.common.net.entity.BulkFriendsEntity) p11.getBulkFriends().get(0)).getUrls() == null) || (((com.yunke.common.net.entity.BulkFriendsEntity) p11.getBulkFriends().get(0)).getUrls().size() <= 0)))) {
                        kotlin.Unit v11_35 = this.a;
                        if (v11_35 != null) {
                            v5 = v11_35;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v5.ivImgs.setVisibility(8);
                    } else {
                        android.widget.TextView v0_182 = this.a;
                        if (v0_182 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v0_182 = 0;
                        }
                        v0_182.ivImgs.setVisibility(this.getVisibility());
                        android.widget.TextView v0_184 = this.a;
                        if (v0_184 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v0_184 = 0;
                        }
                        v0_184.ivImgs.b();
                        android.widget.TextView v0_186 = this.a;
                        if (v0_186 != null) {
                            v5 = v0_186;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v5.ivImgs.setImages(((com.yunke.common.net.entity.BulkFriendsEntity) p11.getBulkFriends().get(0)).getUrls());
                    }
                } else {
                    android.widget.TextView v0_188 = this.a;
                    if (v0_188 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_188 = 0;
                    }
                    v0_188.ivImgs.setVisibility(this.getVisibility());
                    android.widget.TextView v0_190 = this.a;
                    if (v0_190 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_190 = 0;
                    }
                    v0_190.ivImgs.b();
                    android.widget.TextView v0_192 = this.a;
                    if (v0_192 != null) {
                        v5 = v0_192;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v5.ivImgs.setImages(p11.getPics());
                }
            }
            return;
        }
    }

    private final void h()
    {
        String v0_0 = this.b;
        if (v0_0 != null) {
            android.widget.TextView v1_48 = v0_0.getReward();
            com.yunke.helper.ui.databinding.WindowLatestTaskBinding v5 = 0;
            if ((v1_48 == null) || (v1_48.getIsEnable() != 1)) {
                android.widget.TextView v1_5 = this.a;
                if (v1_5 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_5 = 0;
                }
                v1_5.ivRedEnvelopes.setVisibility(8);
                android.widget.TextView v1_18 = this.a;
                if (v1_18 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_18 = 0;
                }
                v1_18.tvTaskReward.setVisibility(8);
            } else {
                android.widget.TextView v1_36 = this.a;
                if (v1_36 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_36 = 0;
                }
                v1_36.ivRedEnvelopes.setVisibility(0);
                android.widget.TextView v1_52 = this.a;
                if (v1_52 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_52 = 0;
                }
                v1_52.tvTaskReward.setVisibility(0);
                android.widget.TextView v1_61 = this.a;
                if (v1_61 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_61 = 0;
                }
                android.widget.ImageView v6_41;
                android.widget.TextView v1_74 = v1_61.tvTaskReward;
                if (v0_0.getReward().getType() != 1) {
                    v6_41 = this.i((((double) v0_0.getReward().getMin()) / 4636737291354636288));
                } else {
                    v6_41 = "最高￥99";
                }
                int v7_11 = new StringBuilder();
                v7_11.append("完成任务您可获得");
                v7_11.append(v6_41);
                v7_11.append("元奖励");
                v1_74.setText(v7_11.toString());
            }
            if (android.text.TextUtils.isEmpty(v0_0.getEndTime())) {
                android.widget.TextView v1_105 = this.a;
                if (v1_105 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_105 = 0;
                }
                v1_105.ivTaskEndTime.setVisibility(8);
                android.widget.TextView v1_107 = this.a;
                if (v1_107 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_107 = 0;
                }
                v1_107.tvTaskEndTime.setVisibility(8);
            } else {
                android.widget.TextView v1_109 = this.a;
                if (v1_109 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_109 = 0;
                }
                v1_109.ivTaskEndTime.setVisibility(0);
                android.widget.TextView v1_111 = this.a;
                if (v1_111 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_111 = 0;
                }
                android.widget.ImageView v6_6;
                v1_111.tvTaskEndTime.setVisibility(0);
                android.widget.ImageView v6_0 = new java.util.Date().getTime();
                String v8_0 = v0_0.getEndTime();
                String v9_1 = new StringBuilder();
                v9_1.append("--Date().time--");
                v9_1.append(v6_0);
                v9_1.append("---it.endTime--");
                v9_1.append(v8_0);
                com.yunke.util.LogUtils.a.c(v9_1.toString());
                android.widget.TextView v1_1 = v0_0.getEndTime();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "it.endTime");
                if (!kotlin.text.StringsKt.contains$default(v1_1, "+", 0, 2, 0)) {
                    v6_6 = com.yunke.common.utils.e.E(v0_0.getEndTime());
                } else {
                    v6_6 = com.yunke.common.utils.e.C(v0_0.getEndTime());
                }
                android.widget.TextView v1_6 = this.a;
                if (v1_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_6 = 0;
                }
                android.widget.TextView v1_7 = v1_6.tvTaskEndTime;
                android.widget.ImageView v6_7 = com.yunke.common.utils.e.o(new java.util.Date().getTime(), v6_6);
                int v7_2 = new StringBuilder();
                v7_2.append("距离任务结束还有");
                v7_2.append(v6_7);
                v1_7.setText(v7_2.toString());
            }
            android.widget.TextView v1_8 = this.a;
            if (v1_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_8 = 0;
            }
            android.widget.TextView v1_9 = v1_8.tvTaskText;
            int v7_3 = v0_0.getTaskType();
            String v8_5 = v0_0.getTaskTypeQ();
            String v9_2 = v0_0.getIsCondition();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_2, "it.isCondition");
            v1_9.setText(com.yunke.helper.ui.task.TaskDataUtils.B(com.yunke.helper.ui.task.TaskDataUtils.a, v7_3, v8_5, v9_2, 0, 8, 0));
            android.widget.TextView v1_11 = this.a;
            if (v1_11 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_11 = 0;
            }
            v1_11.clAddFriends.setVisibility(8);
            android.widget.TextView v1_13 = this.a;
            if (v1_13 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_13 = 0;
            }
            v1_13.tvTaskTitle.setVisibility(8);
            android.widget.TextView v1_15 = this.a;
            if (v1_15 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_15 = 0;
            }
            v1_15.ivImgs.setVisibility(8);
            android.widget.TextView v1_17 = this.a;
            if (v1_17 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_17 = 0;
            }
            v1_17.clVideo.setVisibility(8);
            android.widget.TextView v1_20 = this.a;
            if (v1_20 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_20 = 0;
            }
            v1_20.clLink.setVisibility(8);
            android.widget.TextView v1_22 = this.a;
            if (v1_22 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_22 = 0;
            }
            v1_22.ivLinkThumb.setVisibility(8);
            android.widget.TextView v1_24 = this.a;
            if (v1_24 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_24 = 0;
            }
            v1_24.tvLinkContent.setVisibility(8);
            android.widget.TextView v1_26 = this.a;
            if (v1_26 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_26 = 0;
            }
            v1_26.clAddFriends.setVisibility(8);
            android.widget.TextView v1_28 = v0_0.getTaskType();
            if (v1_28 != null) {
                switch (v1_28.hashCode()) {
                    case 49:
                        if (v1_28.equals("1")) {
                        }
                        break;
                    case 50:
                        if (v1_28.equals("2")) {
                        }
                        break;
                    case 51:
                        if (v1_28.equals("3")) {
                            android.widget.TextView v1_94 = this.a;
                            if (v1_94 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v1_94 = 0;
                            }
                            v1_94.clAddFriends.setVisibility(0);
                            android.widget.TextView v1_96 = this.a;
                            if (v1_96 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v1_96 = 0;
                            }
                            String v2_13;
                            if (!android.text.TextUtils.equals(v0_0.getTaskTypeQ(), "1")) {
                                v2_13 = "手机号总个数";
                            } else {
                                v2_13 = "手机号/微信号总个数";
                            }
                            v1_96.tvAddFriendDesc.setText(v2_13);
                            android.widget.TextView v1_98 = this.a;
                            if (v1_98 != null) {
                                v5 = v1_98;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            android.widget.TextView v1_99 = v5.tvAddFriendStatistics;
                            String v2_14 = v0_0.getDoneQuan();
                            String v0_8 = v0_0.getTaskQuan();
                            StringBuilder v3_11 = new StringBuilder();
                            v3_11.append(v2_14);
                            v3_11.append(" / ");
                            v3_11.append(v0_8);
                            v1_99.setText(v3_11.toString());
                            return;
                        }
                    case 52:
                        if (v1_28.equals("4")) {
                            android.widget.TextView v1_60 = com.yunke.util.LogUtils.a;
                            v1_60.c("----111");
                            android.widget.ImageView v6_15 = this.a;
                            if (v6_15 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v6_15 = 0;
                            }
                            v6_15.clLink.setVisibility(8);
                            if (v0_0.getType() != 8) {
                                String v0_3 = this.a;
                                if (v0_3 != null) {
                                    v5 = v0_3;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                }
                                v5.vMaterial.setVisibility(8);
                                return;
                            } else {
                                v1_60.c("----222");
                                android.widget.TextView v1_62 = this.a;
                                if (v1_62 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v1_62 = 0;
                                }
                                v1_62.ivLinkThumb.setVisibility(8);
                                android.widget.TextView v1_64 = this.a;
                                if (v1_64 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v1_64 = 0;
                                }
                                v1_64.tvLinkContent.setVisibility(8);
                                android.widget.TextView v1_66 = this.a;
                                if (v1_66 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v1_66 = 0;
                                }
                                v1_66.clLink.setVisibility(this.getVisibility());
                                if (android.text.TextUtils.isEmpty(v0_0.getTitle())) {
                                    android.widget.TextView v1_70 = this.a;
                                    if (v1_70 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v1_70 = 0;
                                    }
                                    v1_70.tvLinkContent.setVisibility(8);
                                } else {
                                    android.widget.TextView v1_72 = this.a;
                                    if (v1_72 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v1_72 = 0;
                                    }
                                    v1_72.tvLinkContent.setVisibility(this.getVisibility());
                                    android.widget.TextView v1_75 = this.a;
                                    if (v1_75 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v1_75 = 0;
                                    }
                                    v1_75.tvLinkContent.setText(v0_0.getTitle());
                                }
                                if (android.text.TextUtils.isEmpty(v0_0.getImagePath())) {
                                    android.widget.TextView v1_79 = this.a;
                                    if (v1_79 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v1_79 = 0;
                                    }
                                    v1_79.ivLinkThumb.setVisibility(8);
                                } else {
                                    android.widget.TextView v1_81 = this.a;
                                    if (v1_81 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v1_81 = 0;
                                    }
                                    v1_81.ivLinkThumb.setVisibility(this.getVisibility());
                                    android.widget.TextView v1_86 = com.bumptech.glide.b.F(this.c).X(((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().i()).x(2131231034)).x0(2131231034))).O(v0_0.getImagePath());
                                    android.widget.ImageView v6_32 = this.a;
                                    if (v6_32 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v6_32 = 0;
                                    }
                                    v1_86.p1(v6_32.ivLinkThumb);
                                }
                                if (android.text.TextUtils.isEmpty(v0_0.getRemark())) {
                                    String v0_5 = this.a;
                                    if (v0_5 != null) {
                                        v5 = v0_5;
                                    } else {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    }
                                    v5.tvTaskTitle.setVisibility(8);
                                    return;
                                } else {
                                    android.widget.TextView v1_89 = this.a;
                                    if (v1_89 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v1_89 = 0;
                                    }
                                    v1_89.tvTaskTitle.setVisibility(0);
                                    android.widget.TextView v1_91 = this.a;
                                    if (v1_91 != null) {
                                        v5 = v1_91;
                                    } else {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    }
                                    v5.tvTaskTitle.setText(v0_0.getRemark());
                                    return;
                                }
                            }
                        }
                    case 53:
                        if (v1_28.equals("5")) {
                        }
                        break;
                    case 54:
                    default:
                        break;
                    case 55:
                        if (v1_28.equals("7")) {
                            android.widget.TextView v1_33 = this.a;
                            if (v1_33 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v1_33 = 0;
                            }
                            v1_33.clBatch.setVisibility(0);
                            android.widget.TextView v1_35 = v0_0.getTaskType();
                            if (v1_35 != null) {
                                switch (v1_35.hashCode()) {
                                    case 55:
                                        if (v1_35.equals("7")) {
                                            android.widget.TextView v1_50 = this.a;
                                            if (v1_50 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v1_50 = 0;
                                            }
                                            v1_50.image.setImageResource(2131231368);
                                            android.widget.TextView v1_53 = this.a;
                                            if (v1_53 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v1_53 = 0;
                                            }
                                            android.widget.TextView v1_54 = v1_53.tvBatchDesc;
                                            String v2_6 = v0_0.getTaskQuan();
                                            StringBuilder v3_6 = new StringBuilder();
                                            v3_6.append("涉及到");
                                            v3_6.append(v2_6);
                                            v3_6.append("个好友数据");
                                            v1_54.setText(v3_6.toString());
                                        }
                                        break;
                                    case 56:
                                        if (v1_35.equals("8")) {
                                            android.widget.TextView v1_43 = this.a;
                                            if (v1_43 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v1_43 = 0;
                                            }
                                            v1_43.image.setImageResource(2131231367);
                                            android.widget.TextView v1_45 = this.a;
                                            if (v1_45 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v1_45 = 0;
                                            }
                                            android.widget.TextView v1_47 = v1_45.tvBatchDesc;
                                            String v2_3 = v0_0.getTaskQuan();
                                            StringBuilder v3_4 = new StringBuilder();
                                            v3_4.append("涉及到");
                                            v3_4.append(v2_3);
                                            v3_4.append("个好友数据");
                                            v1_47.setText(v3_4.toString());
                                        }
                                        break;
                                    case 57:
                                        if (v1_35.equals("9")) {
                                            android.widget.TextView v1_38 = this.a;
                                            if (v1_38 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v1_38 = 0;
                                            }
                                            v1_38.image.setImageResource(2131231367);
                                            android.widget.TextView v1_40 = this.a;
                                            if (v1_40 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v1_40 = 0;
                                            }
                                            android.widget.TextView v1_41 = v1_40.tvBatchDesc;
                                            String v2_1 = v0_0.getTaskQuan();
                                            StringBuilder v3_2 = new StringBuilder();
                                            v3_2.append("涉及到");
                                            v3_2.append(v2_1);
                                            v3_2.append("个好友数据");
                                            v1_41.setText(v3_2.toString());
                                        }
                                        break;
                                    default:
                                }
                            }
                            android.widget.TextView v1_55 = this.a;
                            if (v1_55 != null) {
                                v5 = v1_55;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            android.widget.TextView v1_56 = v5.tvBatchStatistics;
                            String v2_8 = v0_0.getDoneQuan();
                            String v0_1 = v0_0.getTaskQuan();
                            StringBuilder v3_8 = new StringBuilder();
                            v3_8.append(v2_8);
                            v3_8.append(" / ");
                            v3_8.append(v0_1);
                            v1_56.setText(v3_8.toString());
                            return;
                        }
                    case 56:
                        if (v1_28.equals("8")) {
                        }
                        break;
                    case 57:
                        if (v1_28.equals("9")) {
                        }
                        break;
                }
                this.g(v0_0);
                return;
            }
            String v2_16 = v0_0.getTaskType();
            String v0_10 = v0_0.getTaskTypeQ();
            android.widget.ImageView v6_40 = new StringBuilder();
            v6_40.append("---WindowLatestTask bindData else 兜底---taskType=");
            v6_40.append(v2_16);
            v6_40.append("---taskTypeQ=");
            v6_40.append(v0_10);
            com.yunke.util.LogUtils.a.c(v6_40.toString());
            String v0_12 = this.a;
            if (v0_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_12 = 0;
            }
            v0_12.clAddFriends.setVisibility(8);
            String v0_14 = this.a;
            if (v0_14 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_14 = 0;
            }
            v0_14.clBatch.setVisibility(8);
            String v0_16 = this.a;
            if (v0_16 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_16 = 0;
            }
            v0_16.clVideo.setVisibility(8);
            String v0_18 = this.a;
            if (v0_18 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_18 = 0;
            }
            v0_18.clLink.setVisibility(8);
            String v0_20 = this.a;
            if (v0_20 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_20 = 0;
            }
            v0_20.ivLinkThumb.setVisibility(8);
            String v0_22 = this.a;
            if (v0_22 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_22 = 0;
            }
            v0_22.tvLinkContent.setVisibility(8);
            String v0_24 = this.a;
            if (v0_24 != null) {
                v5 = v0_24;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v5.ivImgs.setVisibility(8);
        }
        return;
    }

    private final String i(double p3)
    {
        java.text.DecimalFormat v0_1 = new java.text.DecimalFormat("0.##");
        v0_1.setRoundingMode(java.math.RoundingMode.FLOOR);
        String v3_1 = v0_1.format(p3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "format.format(number)");
        return v3_1;
    }

    private final void j()
    {
        com.yunke.util.LogUtils.a.c("------隐藏任务");
        com.yunke.common.utils.b0.r("key_window_show_time", System.currentTimeMillis());
        com.yunke.helper.ui.FloatWindowUtils.Q().P("fl_window_latest_task");
        return;
    }

    private final void k(android.content.Context p2)
    {
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        com.yunke.helper.ui.databinding.WindowLatestTaskBinding v2_2 = com.yunke.helper.ui.databinding.WindowLatestTaskBinding.inflate(android.view.LayoutInflater.from(p2), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "inflate(LayoutInflater.from(context), this, true)");
        this.a = v2_2;
        this.m();
        return;
    }

    private final void l(String p5)
    {
        if ((p5 != null) && (p5.length() != 0)) {
            android.app.Application v3_1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "mContext");
            String v1_2 = com.yunke.login.l0.C().userId;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "getNotNullAPPUser().userId");
            com.yunke.helper.autoTask.TaskWindowsManager.a.m(v3_1, v1_2, p5);
            return;
        } else {
            com.yunke.helper.autoTask.TaskWindowsManager v5_1 = this.b;
            if (v5_1 != null) {
                com.yunke.helper.autoTask.TaskWindowsManager v5_2;
                String v2_0 = 0;
                if (v5_1 == null) {
                    v5_2 = 0;
                } else {
                    v5_2 = v5_1.getTaskKey();
                }
                if ((v5_2 != null) && (v5_2.length() != 0)) {
                    android.app.Application v3_0 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "mContext");
                    String v1_4 = com.yunke.login.l0.C().userId;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "getNotNullAPPUser().userId");
                    com.yunke.common.net.entity.TaskEntity v0_1 = this.b;
                    if (v0_1 != null) {
                        v2_0 = v0_1.getTaskKey();
                    }
                    if (v2_0 == null) {
                        v2_0 = "";
                    }
                    com.yunke.helper.autoTask.TaskWindowsManager.a.m(v3_0, v1_4, v2_0);
                }
            }
            return;
        }
    }

    private final void m()
    {
        android.widget.TextView v0_0 = this.a;
        com.yunke.helper.ui.l9 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvLater.setOnClickListener(new com.yunke.helper.ui.k9(this));
        android.widget.TextView v0_1 = this.a;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        com.blankj.utilcode.util.u.q(v1_0.tvStart, 3000, new com.yunke.helper.ui.l9(this));
        return;
    }

    private static final void n(com.yunke.helper.ui.WindowLatestTask p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        android.widget.Toast v1_3 = p1.l(0).j();
        if (v1_3.c != null) {
            android.widget.Toast.makeText(v1_3.getContext(), "将不再提醒您该任务，可在任务列表查找任务去执行", 1).show();
        }
        return;
    }

    private static final void o(com.yunke.helper.ui.WindowLatestTask p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (!com.yunke.helper.ui.task.TaskDataUtils.a.D(p2.b)) {
            String v3_7 = com.yunke.common.net.d.with();
            int v0_0 = new com.yunke.common.net.request.TaskKeyBody();
            String v1_0 = p2.b;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
            v3_7.X0(v0_0.taskKey(v1_0.getTaskKey())).enqueue(new com.yunke.helper.ui.WindowLatestTask$setListener$2$1(p2));
            return;
        } else {
            android.widget.Toast v2_2 = p2.l(0).j();
            if (v2_2.c != null) {
                android.widget.Toast.makeText(v2_2.getContext(), "该功能仅限企业高级版/旗舰版使用\n您当前所在企业为标准版\n请联系客户成功升级后使用", 1).show();
            }
            return;
        }
    }

    public boolean dispatchKeyEvent(android.view.KeyEvent p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "event");
        return super.dispatchKeyEvent(p2);
    }

    public final android.content.Context getMContext()
    {
        return this.c;
    }

    public final com.yunke.common.net.entity.TaskEntity getTaskData()
    {
        return this.b;
    }

    public final void hideWindowEvent(com.yunke.common.event.HideNewTaskWindowEvent p1)
    {
        this.j();
        return;
    }

    protected void onAttachedToWindow()
    {
        super.onAttachedToWindow();
        this.setVisibility(0);
        return;
    }

    protected void onDetachedFromWindow()
    {
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        super.onDetachedFromWindow();
        return;
    }

    public final void setMContext(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.c = p2;
        return;
    }

    public final void setTaskData(com.yunke.common.net.entity.TaskEntity p1)
    {
        this.b = p1;
        return;
    }

    public void setVisibility(int p3)
    {
        if (p3 == null) {
            super.setVisibility(p3);
            android.view.animation.Animation v0_5 = com.yunke.helper.ui.wxWindows.FloatWindowManager.a.e();
            if (v0_5 == null) {
                if (this.b == null) {
                    com.yunke.util.LogUtils.a.c("---WindowLatestTask---consumePendingTaskEntity 为空且无历史 taskData，不渲染");
                }
            } else {
                this.b = v0_5;
                new com.google.gson.Gson().toJson(this.b);
                this.h();
            }
        }
        com.yunke.helper.ui.WindowLatestTask$setVisibility$1 v1_1;
        if (p3 != null) {
            v1_1 = 2130772006;
        } else {
            v1_1 = 2130772004;
        }
        android.view.animation.Animation v0_4 = android.view.animation.AnimationUtils.loadAnimation(this.c, v1_1);
        v0_4.setAnimationListener(new com.yunke.helper.ui.WindowLatestTask$setVisibility$1(p3, this));
        androidx.constraintlayout.widget.ConstraintLayout v3_1 = this.a;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        v3_1.clContainer.startAnimation(v0_4);
        return;
    }
}
