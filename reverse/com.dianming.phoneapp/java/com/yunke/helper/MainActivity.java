package com.yunke.helper;
public class MainActivity extends androidx.appcompat.app.AppCompatActivity implements android.view.View$OnClickListener {
    android.widget.EditText a;
    android.widget.EditText b;

    public MainActivity()
    {
        return;
    }

    private void J()
    {
        android.view.View v3 = com.yunke.helper.R$id.btn_open_wechat;
        int v5 = com.yunke.helper.R$id.btn_stop_task;
        int v7 = com.yunke.helper.R$id.btn_send_message2friends;
        int v9 = com.yunke.helper.R$id.btn_add_contact_friends;
        int v11 = com.yunke.helper.R$id.speed_detection_die_powder;
        int v13 = com.yunke.helper.R$id.send_group_business_card;
        int v15 = com.yunke.helper.R$id.news_detection_die_powder;
        int v17 = com.yunke.helper.R$id.phone_relevance_wechat;
        int v2 = 0;
        while (v2 < 19) {
            this.findViewById(new int[] {com.yunke.helper.R$id.btn_open_accessbility, com.yunke.helper.R$id.btn_verify_wechat_version})[v2]).setOnClickListener(this);
            v2++;
        }
        return;
    }

    private void K()
    {
        if (android.text.TextUtils.isEmpty(com.yunke.common.utils.b0.h("key_wechat_id_config_file_name", ""))) {
            android.widget.Toast.makeText(this, "请校对微信版本", 0).show();
        }
        return;
    }

    public void onClick(android.view.View p3)
    {
        java.util.List v3_1 = p3.getId();
        if (v3_1 != com.yunke.helper.R$id.btn_open_accessbility) {
            if ((v3_1 != com.yunke.helper.R$id.btn_goup_add_friend) && (v3_1 != com.yunke.helper.R$id.btn_add_friend_by_search)) {
                if (v3_1 != com.yunke.helper.R$id.btn_add_contact_friends) {
                    if ((v3_1 != com.yunke.helper.R$id.btn_get_wechat_lable) && ((v3_1 != com.yunke.helper.R$id.btn_send_message2friends) && ((v3_1 != com.yunke.helper.R$id.btn_send_message2group) && ((v3_1 != com.yunke.helper.R$id.btn_send_senior_friend) && (v3_1 != com.yunke.helper.R$id.speed_detection_die_powder))))) {
                        if (v3_1 != com.yunke.helper.R$id.btn_stop_task) {
                            if (v3_1 != com.yunke.helper.R$id.btn_open_wechat) {
                                if ((v3_1 != com.yunke.helper.R$id.send_group_collect) && ((v3_1 != com.yunke.helper.R$id.send_group_business_card) && ((v3_1 != com.yunke.helper.R$id.send_group_file) && (v3_1 != com.yunke.helper.R$id.news_detection_die_powder)))) {
                                    if (v3_1 != com.yunke.helper.R$id.delete_die_powder) {
                                        if (v3_1 != com.yunke.helper.R$id.phone_relevance_wechat) {
                                            if (v3_1 != com.yunke.helper.R$id.suicide_wechat) {
                                                if (v3_1 == com.yunke.helper.R$id.btn_verify_wechat_version) {
                                                    com.yunke.helper.task.m4.R4(this);
                                                }
                                            } else {
                                                com.yunke.helper.task.m4.J4(this);
                                                return;
                                            }
                                        } else {
                                            com.yunke.helper.task.m4.e4(this, java.util.Arrays.asList(new String[] {"17612256497", "13383989878", "18511872523"})));
                                            return;
                                        }
                                    } else {
                                        com.yunke.helper.task.m4.h3(this, java.util.Arrays.asList(new String[] {"云客1", "云客test"})));
                                        return;
                                    }
                                }
                            } else {
                                com.yunke.helper.util.g.S(this);
                                return;
                            }
                        } else {
                            com.yunke.helper.task.m4.j5();
                            return;
                        }
                    }
                } else {
                    com.yunke.helper.task.m4.j2(this, 0, 0, 0, 0);
                    return;
                }
            }
            return;
        } else {
            com.yunke.helper.accessibility.n.I0(this);
            return;
        }
    }

    protected void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        this.setContentView(com.yunke.helper.R$layout.activity_main);
        this.setSupportActionBar(((androidx.appcompat.widget.Toolbar) this.findViewById(com.yunke.helper.R$id.toolbar)));
        this.a = ((android.widget.EditText) this.findViewById(com.yunke.helper.R$id.et_seng_message));
        this.b = ((android.widget.EditText) this.findViewById(com.yunke.helper.R$id.et_seng_message_search));
        ((com.google.android.material.floatingactionbutton.FloatingActionButton) this.findViewById(com.yunke.helper.R$id.fab)).setOnClickListener(new com.yunke.helper.MainActivity$a(this));
        this.J();
        com.yunke.util.b.f();
        return;
    }

    public boolean onCreateOptionsMenu(android.view.Menu p3)
    {
        this.getMenuInflater().inflate(com.yunke.helper.R$menu.menu_main, p3);
        return 1;
    }

    public boolean onOptionsItemSelected(android.view.MenuItem p3)
    {
        if (p3.getItemId() != com.yunke.helper.R$id.action_settings) {
            return super.onOptionsItemSelected(p3);
        } else {
            return 1;
        }
    }

    protected void onResume()
    {
        super.onResume();
        this.K();
        com.yunke.helper.a0.n().p().l0(Boolean.TRUE);
        return;
    }
}
