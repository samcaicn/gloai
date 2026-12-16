package com.bytedance.android.live.core.setting;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.core.internal.view.SupportMenu;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.k;
import com.bytedance.android.live.core.utils.ac;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.List;

/* compiled from: SettingFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class k extends com.bytedance.android.live.core.f.a {

    /* renamed from: a, reason: collision with root package name */
    private RecyclerView f3574a;

    /* renamed from: b, reason: collision with root package name */
    private EditText f3575b;

    /* renamed from: c, reason: collision with root package name */
    private List<SettingKey> f3576c;
    private List<SettingKey> d;
    private p<SettingKey> e;
    private a f;

    /* compiled from: SettingFragment.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        void onValueChanged(List<SettingKey> list, SettingKey settingKey, String str);
    }

    public static k a(List<SettingKey> list) {
        List<SettingKey> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        k kVar = new k();
        kVar.f3576c = list2;
        return kVar;
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_setting, "layout", "ttlive_fragment_setting"), viewGroup, false, "com.byted.broadcast.lite");
        this.f3574a = (RecyclerView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.rv_settings, "id", "rv_settings")), RecyclerView.class, "com.byted.broadcast.lite");
        this.f3575b = (EditText) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.et_search, "id", "et_search")), EditText.class, "com.byted.broadcast.lite");
        return inflate;
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        this.f3574a.setLayoutManager(new LinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 1, false));
        this.d = this.f3576c;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.d);
        this.e = anonymousClass1;
        this.f3574a.setAdapter(anonymousClass1);
        this.f3575b.addTextChangedListener(new AnonymousClass2());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SettingFragment.java */
    /* renamed from: com.bytedance.android.live.core.setting.k$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class AnonymousClass1 extends p<SettingKey> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ k f3577a;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        AnonymousClass1(com.bytedance.android.live.core.setting.k r3, android.content.Context r4, java.util.List r5) {
            /*
                r2 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                android.content.Context r4 = (android.content.Context) r4
                java.lang.Class<java.util.List> r0 = java.util.List.class
                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                java.util.List r5 = (java.util.List) r5
                r2.f3577a = r3
                r2.<init>(r4, r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.core.setting.k.AnonymousClass1.<init>(com.bytedance.android.live.core.setting.k, android.content.Context, java.util.List):void");
        }

        @Override // com.bytedance.android.live.core.setting.p
        public /* synthetic */ void a(com.bytedance.android.live.core.widget.b.a aVar, SettingKey settingKey, int i) {
            b2(aVar, (SettingKey) ZeusTransformUtils.preCheckCast(settingKey, SettingKey.class, "com.byted.broadcast.lite"), i);
        }

        @Override // com.bytedance.android.live.core.setting.p
        public /* synthetic */ void b(com.bytedance.android.live.core.widget.b.a aVar, SettingKey settingKey, int i) {
            a2(aVar, (SettingKey) ZeusTransformUtils.preCheckCast(settingKey, SettingKey.class, "com.byted.broadcast.lite"), i);
        }

        @Override // com.bytedance.android.live.core.setting.p
        public int a(int i) {
            return ZeusTransformUtils.mapRes(R.layout.ttlive_item_abtest, "layout", "ttlive_item_abtest");
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(com.bytedance.android.live.core.widget.b.a aVar, SettingKey settingKey, int i) {
            aVar.a(ZeusTransformUtils.mapRes(R.id.title, "id", "title"), n.c(settingKey));
            aVar.a(ZeusTransformUtils.mapRes(R.id.description, "id", "description"), k.a(settingKey));
        }

        /* renamed from: b, reason: avoid collision after fix types in other method */
        public void b2(com.bytedance.android.live.core.widget.b.a aVar, final SettingKey settingKey, final int i) {
            final String[] f = n.f(settingKey);
            if (f != null && f.length > 0) {
                new AlertDialog.Builder((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f3577a.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).setTitle(n.d(settingKey)).setSingleChoiceItems(this.f3577a.b(settingKey), -1, new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.core.setting.-$$Lambda$k$1$LU3TOqY-Qflixl6VlDP0h9UhGW4
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i2) {
                        k.AnonymousClass1.this.a(f, settingKey, i, dialogInterface, i2);
                    }
                }).create().show();
            } else {
                com.bytedance.android.live.core.setting.a.a().a(new a() { // from class: com.bytedance.android.live.core.setting.-$$Lambda$k$1$bsVnI-YNmk87wsMIeq3Ky-nWFOE
                    @Override // com.bytedance.android.live.core.setting.k.a
                    public final void onValueChanged(List list, SettingKey settingKey2, String str) {
                        k.AnonymousClass1.this.a(list, settingKey2, str);
                    }
                }).a(settingKey).a(i).a(new Consumer() { // from class: com.bytedance.android.live.core.setting.-$$Lambda$kMWjOTy1VtPLqjDgxDuQpG9ZyZc
                    public final void accept(Object obj) {
                        k.AnonymousClass1.this.notifyItemChanged(((Integer) obj).intValue());
                    }
                }).a(this.f3577a.getFragmentManager());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(String[] strArr, SettingKey settingKey, int i, DialogInterface dialogInterface, int i2) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            if (i2 >= 0) {
                if (i2 == strArr.length) {
                    this.f3577a.a(settingKey, null, true);
                } else {
                    this.f3577a.a(settingKey, strArr[i2].split(":")[0], true);
                }
                notifyItemChanged(i);
            }
            dialogInterface2.dismiss();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(List list, SettingKey settingKey, String str) {
            this.f3577a.a(settingKey, str, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SettingFragment.java */
    /* renamed from: com.bytedance.android.live.core.setting.k$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class AnonymousClass2 implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        AnonymousClass2() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            final CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
            Observable.fromIterable(k.this.d).filter(new Predicate() { // from class: com.bytedance.android.live.core.setting.-$$Lambda$k$2$t0q-yZBoBiCPah3RAVIiNW_cuRY
                public final boolean test(Object obj) {
                    boolean a2;
                    a2 = k.AnonymousClass2.a(charSequence2, (SettingKey) obj);
                    return a2;
                }
            }).toList().subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.core.setting.-$$Lambda$k$2$14xkuGaLRCjIF2sJ5zm0xCovnYI
                public final void accept(Object obj) {
                    k.AnonymousClass2.this.a((List) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.live.core.setting.-$$Lambda$k$2$tuHW_uM2HLBXYfUCFr97WTH6knc
                public final void accept(Object obj) {
                    k.AnonymousClass2.a((Throwable) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean a(CharSequence charSequence, SettingKey settingKey) throws Exception {
            return settingKey.getName().toLowerCase().contains(((CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite")).toString().toLowerCase());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(List list) throws Exception {
            k.this.e.a((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
            k.this.e.notifyDataSetChanged();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(Throwable th) throws Exception {
            Logger.e(th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(SettingKey settingKey, String str, boolean z) {
        a aVar = this.f;
        if (aVar != null) {
            aVar.onValueChanged(this.f3576c, settingKey, str);
        }
        if (z) {
            n.a(settingKey, str);
        }
    }

    public static CharSequence a(SettingKey settingKey) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "[ ");
        int length = spannableStringBuilder.length();
        String a2 = n.a(settingKey);
        String b2 = n.b(settingKey);
        if (n.b()) {
            spannableStringBuilder.append((CharSequence) " debug:").append((CharSequence) ac.a(n.h(settingKey)));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(SupportMenu.CATEGORY_MASK), length, spannableStringBuilder.length(), 33);
        } else if (TextUtils.isEmpty(b2) && TextUtils.isEmpty(a2)) {
            spannableStringBuilder.append((CharSequence) " default:").append((CharSequence) String.valueOf(n.g(settingKey)));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-7829368), length, spannableStringBuilder.length(), 33);
        } else if (TextUtils.equals(b2, a2) || TextUtils.isEmpty(b2)) {
            spannableStringBuilder.append((CharSequence) " server:").append((CharSequence) String.valueOf(a2));
        } else if (!TextUtils.isEmpty(b2)) {
            spannableStringBuilder.append((CharSequence) " local:").append((CharSequence) String.valueOf(b2)).append((CharSequence) " server:").append((CharSequence) String.valueOf(a2));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(SupportMenu.CATEGORY_MASK), length, spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.append((CharSequence) " ]\n").append((CharSequence) n.d(settingKey)).append((CharSequence) "\n");
        String[] f = n.f(settingKey);
        if (f != null) {
            for (String str : f) {
                spannableStringBuilder.append((CharSequence) str).append((CharSequence) "\n");
            }
        }
        return spannableStringBuilder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String[] b(SettingKey settingKey) {
        String[] f = n.f(settingKey);
        if (f == null || f.length == 0) {
            return null;
        }
        String[] strArr = new String[f.length + 1];
        for (int i = 0; i < f.length; i++) {
            strArr[i] = f[i];
        }
        strArr[f.length] = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_setting_label_clear, "string", "ttlive_setting_label_clear"));
        return strArr;
    }

    public k a(a aVar) {
        this.f = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        return this;
    }
}
