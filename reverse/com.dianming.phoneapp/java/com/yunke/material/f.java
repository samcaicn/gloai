package com.yunke.material;
public interface f {
    public static final String A = "";
    public static final String B = "";
    public static final String C = "";
    public static final String D = "";
    public static final String E = ".jpg";
    public static final String F = "YunKeHelper";
    public static final String a = "extra_look_photo";
    public static final String b = "extra_current_position";
    public static final String c = "extra_event_bean";
    public static final String d = "extra_item_position";
    public static final String e = "extra_item_id";
    public static final String f = "extra_select_type";
    public static final String g = "extra_video_path";
    public static final String h = "crop_image";
    public static final String i = "extra_photo_path";
    public static final String j = "json_persion_data";
    public static final String k = "extra_video_url";
    public static final String l = "json_teacher_class";
    public static final String m = "extra_is_student";
    public static final String n = "extra_class_id";
    public static final String o = "extra_title";
    public static final String p = "extra_user_id";
    public static final String q = "extra_item_detail_id";
    public static final String r = "json_parent_childs";
    public static final String s = "extra_cell_phone";
    public static final String t = "extra_entity_serilize";
    public static final String u = "extra_entity_array";
    public static final String v = "json_student_parent";
    public static final String w = "extra_is_contact";
    public static final String x = "";
    public static final String y = "";
    public static final String z = "1";

    static f()
    {
        String v0_1 = new StringBuilder();
        v0_1.append(android.os.Environment.getExternalStorageDirectory());
        v0_1.append("/KK/Record/");
        com.yunke.material.f.x = v0_1.toString();
        String v0_3 = new StringBuilder();
        v0_3.append(android.os.Environment.getExternalStorageDirectory());
        v0_3.append("/KK/Cache/");
        com.yunke.material.f.y = v0_3.toString();
        String v0_6 = new StringBuilder();
        v0_6.append(android.os.Environment.getExternalStorageDirectory());
        v0_6.append("/");
        v0_6.append("1");
        v0_6.append("/");
        com.yunke.material.f.A = v0_6.toString();
        String v0_9 = new StringBuilder();
        v0_9.append(android.os.Environment.getExternalStorageDirectory());
        v0_9.append("/KK/Image/");
        String v0_10 = v0_9.toString();
        com.yunke.material.f.B = v0_10;
        StringBuilder v1_8 = new StringBuilder();
        v1_8.append(android.os.Environment.getExternalStorageDirectory());
        v1_8.append("/KK/Image/share/");
        com.yunke.material.f.C = v1_8.toString();
        StringBuilder v1_12 = new StringBuilder();
        v1_12.append(v0_10);
        v1_12.append("video_share_used_pic.png");
        com.yunke.material.f.D = v1_12.toString();
        return;
    }
}
