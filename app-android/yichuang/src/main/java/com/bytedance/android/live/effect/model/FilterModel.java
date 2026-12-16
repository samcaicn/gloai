package com.bytedance.android.live.effect.model;

import android.text.TextUtils;
import com.bytedance.android.live.GsonHelper;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class FilterModel {
    public static final String CONFIG_FILE = "config.json";
    public static final int TYPE_EDIT = 2;
    public static final int TYPE_LOCAL = 1;
    public static final int TYPE_NONE = 0;
    public static final int TYPE_RECORD = 1;
    public static final int TYPE_REMOTE = 2;
    private Effect effect;
    private a filterConfig;
    private int filterType;
    private boolean hasFilterConfig;
    private boolean isNew;
    private LocalFilterModel localFilter;
    private List<String> tags;
    private int usedType;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private class a {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("max")
        private int f4034a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("min")
        private int f4035b;

        /* renamed from: c, reason: collision with root package name */
        @SerializedName("value")
        private int f4036c;
        private int d;
    }

    public FilterModel() {
        this.hasFilterConfig = false;
    }

    public boolean isFilterConfig() {
        return this.hasFilterConfig;
    }

    public FilterModel(Effect effect) {
        this.filterType = 2;
        this.effect = effect;
    }

    public String getEffectId() {
        Effect effect = this.effect;
        return effect != null ? effect.getEffectId() : "";
    }

    public int getMaxLevel() {
        if (this.hasFilterConfig) {
            return this.filterConfig.f4034a;
        }
        return 0;
    }

    public int getCurrentLevel() {
        if (this.hasFilterConfig) {
            return this.filterConfig.d;
        }
        return 0;
    }

    public void setCurrentLevel(int i) {
        this.filterConfig.d = i;
    }

    public int getMinLevel() {
        if (this.hasFilterConfig) {
            return this.filterConfig.f4035b;
        }
        return 0;
    }

    public int getDefaultLevel() {
        if (this.hasFilterConfig) {
            return this.filterConfig.f4036c;
        }
        return 0;
    }

    public boolean isNew() {
        return this.isNew;
    }

    public void setNew(boolean z) {
        this.isNew = z;
    }

    public int getFilterType() {
        return this.filterType;
    }

    public void setFilterType(int i) {
        this.filterType = i;
    }

    public Effect getEffect() {
        return this.effect;
    }

    public void setEffect(Effect effect) {
        this.effect = effect;
    }

    public void setFilterConfig(String str) {
        if (str.equals("")) {
            this.filterConfig = null;
            this.hasFilterConfig = false;
            return;
        }
        try {
            a aVar = (a) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(new JSONObject(str).getJSONObject("filterconfig").toString(), a.class), a.class, "com.byted.broadcast.lite");
            this.filterConfig = aVar;
            this.hasFilterConfig = aVar.f4034a != 0;
            a aVar2 = this.filterConfig;
            aVar2.d = aVar2.f4036c;
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public LocalFilterModel getLocalFilter() {
        return this.localFilter;
    }

    public void setLocalFilter(LocalFilterModel localFilterModel) {
        this.localFilter = localFilterModel;
    }

    public int getUsedType() {
        return this.usedType;
    }

    public void setUsedType(int i) {
        this.usedType = i;
    }

    public String getFilterId() {
        int i = this.filterType;
        if (i != 0 && i != 1) {
            if (i != 2) {
                return null;
            }
            return this.effect.getEffectId();
        }
        LocalFilterModel localFilterModel = this.localFilter;
        if (localFilterModel == null) {
            return null;
        }
        return localFilterModel.getId();
    }

    public String getFilterPath() {
        int i = this.filterType;
        if (i != 0 && i != 1) {
            return (i == 2 && new File(this.effect.getUnzipPath(), CONFIG_FILE).exists()) ? new File(this.effect.getUnzipPath()).getAbsolutePath() : "";
        }
        LocalFilterModel localFilterModel = this.localFilter;
        return localFilterModel == null ? "" : localFilterModel.getFilterFilePath();
    }

    public String getName() {
        int i = this.filterType;
        if (i != 0 && i != 1) {
            if (i != 2) {
                return null;
            }
            return this.effect.getName();
        }
        LocalFilterModel localFilterModel = this.localFilter;
        if (localFilterModel == null) {
            return null;
        }
        return localFilterModel.getName();
    }

    public List<String> getTags() {
        return this.tags;
    }

    public void setTags(List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        ArrayList arrayList = new ArrayList();
        this.tags = arrayList;
        arrayList.addAll(list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (ZeusTransformUtils.instanceOf(obj, FilterModel.class)) {
            return TextUtils.equals(getFilterId(), ((FilterModel) ZeusTransformUtils.preCheckCast(obj, FilterModel.class, "com.byted.broadcast.lite")).getFilterId());
        }
        return false;
    }

    public int hashCode() {
        return getFilterId().hashCode();
    }
}
