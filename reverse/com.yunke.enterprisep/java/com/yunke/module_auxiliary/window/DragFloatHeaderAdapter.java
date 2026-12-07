package com.yunke.module_auxiliary.window;
public final class DragFloatHeaderAdapter extends androidx.recyclerview.widget.RecyclerView$Adapter {
    private com.yunke.module_auxiliary.window.DragFloatHeaderAdapter$HeaderViewHolder _holder;
    private boolean aiAssistVisible;
    private android.text.TextWatcher contentTextWatcher;
    private boolean infoVisible;
    private String lastFollowContent;
    private String lastFollowTime;
    private String leadNickname;

    public DragFloatHeaderAdapter()
    {
        this.leadNickname = "";
        this.lastFollowTime = "—";
        this.lastFollowContent = "—";
        this.infoVisible = 1;
        this.aiAssistVisible = 1;
        return;
    }

    public static synthetic void a(com.yunke.module_auxiliary.window.DragFloatHeaderAdapter p0, android.widget.TextView p1)
    {
        com.yunke.module_auxiliary.window.DragFloatHeaderAdapter.setupLastFollowContentDynamicGravity$lambda$3(p0, p1);
        return;
    }

    private final void applyAiAssistVisibility(com.yunke.module_auxiliary.window.DragFloatHeaderAdapter$HeaderViewHolder p2)
    {
        int v0_1;
        if (!this.aiAssistVisible) {
            v0_1 = 8;
        } else {
            v0_1 = 0;
        }
        if (p2 != null) {
            android.widget.LinearLayout v2_1 = p2.getBinding();
            if (v2_1 != null) {
                android.widget.LinearLayout v2_2 = v2_1.llAiAssistGenerating;
                if (v2_2 != null) {
                    v2_2.setVisibility(v0_1);
                }
            }
        }
        return;
    }

    private final void applyInfoVisibility(com.yunke.module_auxiliary.window.DragFloatHeaderAdapter$HeaderViewHolder p3)
    {
        int v0_1;
        if (!this.infoVisible) {
            v0_1 = 8;
        } else {
            v0_1 = 0;
        }
        if (p3 != null) {
            android.widget.LinearLayout v1_2 = p3.getBinding();
            if (v1_2 != null) {
                android.widget.LinearLayout v1_3 = v1_2.llLeadNickname;
                if (v1_3 != null) {
                    v1_3.setVisibility(v0_1);
                }
            }
        }
        if (p3 != null) {
            android.widget.LinearLayout v1_0 = p3.getBinding();
            if (v1_0 != null) {
                android.widget.LinearLayout v1_1 = v1_0.llLastFollowTime;
                if (v1_1 != null) {
                    v1_1.setVisibility(v0_1);
                }
            }
        }
        if (p3 != null) {
            android.widget.LinearLayout v3_1 = p3.getBinding();
            if (v3_1 != null) {
                android.widget.LinearLayout v3_2 = v3_1.llLastFollowContent;
                if (v3_2 != null) {
                    v3_2.setVisibility(v0_1);
                }
            }
        }
        return;
    }

    public static synthetic void b(android.widget.TextView p0, Runnable p1, android.view.View p2, int p3, int p4, int p5, int p6, int p7, int p8, int p9, int p10)
    {
        com.yunke.module_auxiliary.window.DragFloatHeaderAdapter.setupLastFollowContentDynamicGravity$lambda$4(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
        return;
    }

    private static final void setupLastFollowContentDynamicGravity$lambda$3(com.yunke.module_auxiliary.window.DragFloatHeaderAdapter p0, android.widget.TextView p1)
    {
        p0.syncLastFollowContentGravity(p1);
        return;
    }

    private static final void setupLastFollowContentDynamicGravity$lambda$4(android.widget.TextView p0, Runnable p1, android.view.View p2, int p3, int p4, int p5, int p6, int p7, int p8, int p9, int p10)
    {
        p0.post(p1);
        return;
    }

    private final void syncLastFollowContentGravity(android.widget.TextView p3)
    {
        int v0_0 = p3.getLayout();
        if (v0_0 != 0) {
            int v0_1 = v0_0.getLineCount();
            if (v0_1 >= 1) {
                int v0_2;
                if (v0_1 <= 1) {
                    v0_2 = 8388661;
                } else {
                    v0_2 = 8388659;
                }
                if (p3.getGravity() != v0_2) {
                    p3.setGravity(v0_2);
                }
                return;
            } else {
                return;
            }
        } else {
            return;
        }
    }

    public final boolean getAiAssistVisible()
    {
        return this.aiAssistVisible;
    }

    public final boolean getInfoVisible()
    {
        return this.infoVisible;
    }

    public int getItemCount()
    {
        return 1;
    }

    public final String getLastFollowContent()
    {
        return this.lastFollowContent;
    }

    public final String getLastFollowTime()
    {
        return this.lastFollowTime;
    }

    public final String getLeadNickname()
    {
        return this.leadNickname;
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        this.onBindViewHolder(((com.yunke.module_auxiliary.window.DragFloatHeaderAdapter$HeaderViewHolder) p1), p2);
        return;
    }

    public void onBindViewHolder(com.yunke.module_auxiliary.window.DragFloatHeaderAdapter$HeaderViewHolder p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "holder");
        p2.getBinding().tvLeadNickname.setText(this.leadNickname);
        p2.getBinding().tvLastFollowTime.setText(this.lastFollowTime);
        p2.getBinding().tvLastFollowContent.setText(this.lastFollowContent);
        this.applyInfoVisibility(p2);
        this.applyAiAssistVisibility(p2);
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p1, int p2)
    {
        return this.onCreateViewHolder(p1, p2);
    }

    public com.yunke.module_auxiliary.window.DragFloatHeaderAdapter$HeaderViewHolder onCreateViewHolder(android.view.ViewGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        com.yunke.module_auxiliary.databinding.ItemDragFloatHeaderBinding v2_1 = com.yunke.module_auxiliary.databinding.ItemDragFloatHeaderBinding.inflate(android.view.LayoutInflater.from(p2.getContext()), p2, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "inflate(...)");
        com.yunke.module_auxiliary.window.DragFloatHeaderAdapter$HeaderViewHolder v3_2 = new com.yunke.module_auxiliary.window.DragFloatHeaderAdapter$HeaderViewHolder(v2_1);
        this._holder = v3_2;
        return v3_2;
    }

    public bridge synthetic void onViewRecycled(androidx.recyclerview.widget.RecyclerView$ViewHolder p1)
    {
        this.onViewRecycled(((com.yunke.module_auxiliary.window.DragFloatHeaderAdapter$HeaderViewHolder) p1));
        return;
    }

    public void onViewRecycled(com.yunke.module_auxiliary.window.DragFloatHeaderAdapter$HeaderViewHolder p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "holder");
        super.onViewRecycled(p3);
        int v0_1 = this.contentTextWatcher;
        if (v0_1 != 0) {
            p3.getBinding().tvLastFollowContent.removeTextChangedListener(v0_1);
        }
        this.contentTextWatcher = 0;
        if (this._holder == p3) {
            this._holder = 0;
        }
        return;
    }

    public final void setAiAssistVisible(boolean p1)
    {
        this.aiAssistVisible = p1;
        this.applyAiAssistVisibility(this._holder);
        return;
    }

    public final void setInfoVisible(boolean p1)
    {
        this.infoVisible = p1;
        this.applyInfoVisibility(this._holder);
        return;
    }

    public final void setLastFollowContent(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "value");
        this.lastFollowContent = p2;
        android.widget.TextView v0_1 = this._holder;
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.getBinding();
            if (v0_2 != null) {
                android.widget.TextView v0_3 = v0_2.tvLastFollowContent;
                if (v0_3 != null) {
                    v0_3.setText(p2);
                }
            }
        }
        return;
    }

    public final void setLastFollowTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "value");
        this.lastFollowTime = p2;
        android.widget.TextView v0_1 = this._holder;
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.getBinding();
            if (v0_2 != null) {
                android.widget.TextView v0_3 = v0_2.tvLastFollowTime;
                if (v0_3 != null) {
                    v0_3.setText(p2);
                }
            }
        }
        return;
    }

    public final void setLeadNickname(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "value");
        this.leadNickname = p2;
        android.widget.TextView v0_1 = this._holder;
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.getBinding();
            if (v0_2 != null) {
                android.widget.TextView v0_3 = v0_2.tvLeadNickname;
                if (v0_3 != null) {
                    v0_3.setText(p2);
                }
            }
        }
        return;
    }

    public final void setupLastFollowContentDynamicGravity()
    {
        android.widget.TextView v0_0 = this._holder;
        if (v0_0 != null) {
            android.widget.TextView v0_1 = v0_0.getBinding();
            if (v0_1 != null) {
                android.widget.TextView v0_2 = v0_1.tvLastFollowContent;
                if (v0_2 != null) {
                    androidx.constraintlayout.motion.widget.a v1_2 = this.contentTextWatcher;
                    if (v1_2 != null) {
                        v0_2.removeTextChangedListener(v1_2);
                    }
                    androidx.constraintlayout.motion.widget.a v1_1 = new androidx.constraintlayout.motion.widget.a(this, v0_2, 26);
                    v0_2.addOnLayoutChangeListener(new com.yunke.module_auxiliary.window.a(v0_2, v1_1));
                    com.yunke.module_auxiliary.window.DragFloatHeaderAdapter$setupLastFollowContentDynamicGravity$watcher$1 v2_4 = new com.yunke.module_auxiliary.window.DragFloatHeaderAdapter$setupLastFollowContentDynamicGravity$watcher$1(v0_2, v1_1);
                    this.contentTextWatcher = v2_4;
                    v0_2.addTextChangedListener(v2_4);
                    v0_2.post(v1_1);
                }
            }
        }
        return;
    }
}
