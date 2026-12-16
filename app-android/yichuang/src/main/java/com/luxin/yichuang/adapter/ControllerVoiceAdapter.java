package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.PendantTierBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.six.common.base.BaseRecyclerAdapter;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerVoiceAdapter extends BaseRecyclerAdapter<PendantTierBean> {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;

    /* renamed from: f, reason: collision with root package name */
    public b f18f;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements CompoundButton.OnCheckedChangeListener {
        public final /* synthetic */ String a;
        public final /* synthetic */ PendantTierBean b;

        public a(String str, PendantTierBean pendantTierBean) {
            this.a = str;
            this.b = pendantTierBean;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (!compoundButton.isPressed() || ControllerVoiceAdapter.this.f18f == null) {
                return;
            }
            ControllerVoiceAdapter.this.f18f.a(z, this.a, this.b.getUsePendantCustomEntity());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface b {
        void a(boolean z, String str, PendantCustomEntity pendantCustomEntity);
    }

    public ControllerVoiceAdapter(@Nullable List<PendantTierBean> list) {
        super(R.layout.item_controller_voice, list);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, PendantTierBean pendantTierBean) {
        View view = baseViewHolder.getView(2131365774);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_voice_name);
        Switch r2 = (Switch) baseViewHolder.getView(R.id.switch_voice);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_voice_num);
        r2.setVisibility(0);
        view.setVisibility(0);
        String tierName = pendantTierBean.getTierName();
        r2.setOnCheckedChangeListener(new a(tierName, pendantTierBean));
        if (tierName.contains("背景")) {
            view.setVisibility(8);
            if (!TextUtils.isEmpty(this.d) && this.d.contains("开")) {
                textView.setText("背景声音【已开】");
                r2.setChecked(true);
            } else {
                textView.setText("背景声音【已关】");
                r2.setChecked(false);
            }
            textView2.setText(this.a);
            return;
        }
        if (tierName.contains("音效")) {
            r2.setVisibility(8);
            textView.setText("音乐音效声音大小");
            textView2.setText(this.b);
            return;
        }
        if (tierName.contains("前景")) {
            textView2.setText(this.c);
            if (!TextUtils.isEmpty(this.e) && this.e.contains("开")) {
                textView.setText("前景声音【已开】");
                r2.setChecked(true);
                return;
            } else {
                textView.setText("前景声音【已关】");
                r2.setChecked(false);
                return;
            }
        }
        PendantCustomEntity usePendantCustomEntity = pendantTierBean.getUsePendantCustomEntity();
        if (usePendantCustomEntity == null || !usePendantCustomEntity.isSel()) {
            return;
        }
        if (usePendantCustomEntity.getIsOpenVoice()) {
            textView.setText("挂件：" + usePendantCustomEntity.getPendantName() + "-声音【已开】");
            r2.setChecked(true);
        } else {
            textView.setText("挂件：" + usePendantCustomEntity.getPendantName() + "-声音【已关】");
            r2.setChecked(false);
        }
        textView2.setText(usePendantCustomEntity.getVoiceNum() + "");
        usePendantCustomEntity.getIsVideo();
    }

    public void c(String str) {
        this.d = str;
        notifyItemChanged(0);
    }

    public void d(String str) {
        this.a = str;
        notifyItemChanged(0);
    }

    public void e(b bVar) {
        this.f18f = bVar;
    }

    public void f(String str) {
        this.c = str;
        notifyItemChanged(getData().size() - 1);
    }

    public void g(String str) {
        this.e = str;
        notifyItemChanged(getData().size() - 1);
    }

    public void h(String str) {
        this.b = str;
        notifyItemChanged(1);
    }
}
