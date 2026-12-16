package com.meicam.sdk;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsAssetPackageParticleDescParser {
    public static final int EMITTER_PLACE_BOTTOM = 3;
    public static final int EMITTER_PLACE_CENTER = 4;
    public static final int EMITTER_PLACE_LEFT = 0;
    public static final int EMITTER_PLACE_RIGHT = 1;
    public static final int EMITTER_PLACE_TOP = 2;
    public static final int PARTICLE_TYPE_EYE = 3;
    public static final int PARTICLE_TYPE_GESTURE = 2;
    public static final int PARTICLE_TYPE_MOUTH = 4;
    public static final int PARTICLE_TYPE_NORMAL = 0;
    public static final int PARTICLE_TYPE_TOUCH = 1;
    public int m_ParticleType;
    public ArrayList<NvsParticleEmitterDesc> m_emitters = new ArrayList<>();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class NvsParticleEmitterDesc {
        public int m_emitterPlace = 4;
        public ArrayList<String> m_emitterNames = new ArrayList<>();

        public NvsParticleEmitterDesc() {
        }
    }

    public NvsAssetPackageParticleDescParser(String str) {
        this.m_ParticleType = 0;
        NvsUtils.checkFunctionInMainThread();
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("particleType");
            if (string.equals("touch")) {
                this.m_ParticleType = 1;
            } else if (string.equals("gesture")) {
                this.m_ParticleType = 2;
            } else if (string.equals("eye")) {
                this.m_ParticleType = 3;
            } else if (string.equals("mouth")) {
                this.m_ParticleType = 4;
            }
            JSONArray jSONArray = jSONObject.getJSONArray("emitterDesc");
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    this.m_emitters.add(GetEmitterDescFromJson(jSONArray.getJSONObject(i)));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    private NvsParticleEmitterDesc GetEmitterDescFromJson(JSONObject jSONObject) {
        int i;
        NvsParticleEmitterDesc nvsParticleEmitterDesc = new NvsParticleEmitterDesc();
        String string = jSONObject.has("place") ? jSONObject.getString("place") : "";
        nvsParticleEmitterDesc.m_emitterPlace = 4;
        if (string.equals("left")) {
            nvsParticleEmitterDesc.m_emitterPlace = 0;
        } else {
            if (string.equals("right")) {
                i = 1;
            } else if (string.equals("top")) {
                i = 2;
            } else if (string.equals("bottom")) {
                i = 3;
            }
            nvsParticleEmitterDesc.m_emitterPlace = i;
        }
        if (jSONObject.has("emitterName")) {
            JSONArray jSONArray = jSONObject.getJSONArray("emitterName");
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                nvsParticleEmitterDesc.m_emitterNames.add(jSONArray.getString(i2));
            }
        }
        return nvsParticleEmitterDesc;
    }

    public List<String> GetLeftEyeEmitter() {
        NvsUtils.checkFunctionInMainThread();
        return GetParticlePartitionEmitter(0);
    }

    public int GetLeftEyePlace() {
        NvsUtils.checkFunctionInMainThread();
        return GetParticlePartitionPlace(0);
    }

    public int GetParticlePartitionCount() {
        return this.m_emitters.size();
    }

    public List<String> GetParticlePartitionEmitter(int i) {
        NvsUtils.checkFunctionInMainThread();
        if (i >= this.m_emitters.size()) {
            return null;
        }
        return this.m_emitters.get(i).m_emitterNames;
    }

    public int GetParticlePartitionPlace(int i) {
        NvsUtils.checkFunctionInMainThread();
        if (i >= this.m_emitters.size()) {
            return 4;
        }
        return this.m_emitters.get(i).m_emitterPlace;
    }

    public int GetParticleType() {
        return this.m_ParticleType;
    }

    public List<String> GetRightEyeEmitter() {
        NvsUtils.checkFunctionInMainThread();
        return GetParticlePartitionEmitter(1);
    }

    public int GetRightEyePlace() {
        NvsUtils.checkFunctionInMainThread();
        return GetParticlePartitionPlace(1);
    }
}
