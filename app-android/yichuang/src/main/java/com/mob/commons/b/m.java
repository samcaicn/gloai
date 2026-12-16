package com.mob.commons.b;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.Signature;
import android.os.IBinder;
import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.commons.C0244r;
import com.mob.commons.b.h;
import com.mob.tools.utils.DH;
import java.security.MessageDigest;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class m extends h {
    public String c;
    private String d;

    public m(Context context) {
        super(context);
        this.c = C0244r.b("025b;cjceckMge3dbEhci(ckcjBied.chcbckddfg'iedIddek");
    }

    @Override // com.mob.commons.b.h
    public Intent a() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(C0244r.b("017bGcjceckKge:dbPhci+ckcjLied chcb"), C0244r.b("033b:cjceck1ge)db1hciIckcjIied<chcbckddcb1edh^chdedbdkAe>ciccchUbe")));
        intent.setAction(C0244r.b("040cbh-chcjZdXckAb_cjceck%geWdbNhci3ckcj9ied@chcbckfgfkfhdfcgddekcgdkfhfifjdddcfh"));
        return intent;
    }

    @Override // com.mob.commons.b.h
    public h.b a(IBinder iBinder) {
        h.b bVar = new h.b();
        bVar.a = a(iBinder, C0244r.b("004Qfgdjddek"));
        return bVar;
    }

    private final String a(IBinder iBinder, String str) {
        if (TextUtils.isEmpty(this.d)) {
            try {
                final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                DH.requester(MobSDK.getContext()).getMpfo(this.b, 64).request(new DH.DHResponder() { // from class: com.mob.commons.b.m.1
                    @Override // com.mob.tools.utils.DH.DHResponder
                    public void onResponse(DH.DHResponse dHResponse) {
                        if (dHResponse.getMpfo(new int[0]) != null) {
                            linkedBlockingQueue.offer(dHResponse.getMpfo(new int[0]));
                        } else {
                            linkedBlockingQueue.offer(Boolean.FALSE);
                        }
                    }
                });
                Object poll = linkedBlockingQueue.poll(300L, TimeUnit.MILLISECONDS);
                Signature[] b = poll instanceof Boolean ? null : com.mob.tools.c.b(poll, this.b);
                if (b != null && b.length > 0) {
                    byte[] byteArray = b[0].toByteArray();
                    MessageDigest messageDigest = MessageDigest.getInstance(C0244r.b("004Bdkejecge"));
                    if (messageDigest != null) {
                        byte[] digest = messageDigest.digest(byteArray);
                        StringBuilder sb = new StringBuilder();
                        for (byte b2 : digest) {
                            sb.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3));
                        }
                        this.d = sb.toString();
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return a(str, iBinder, this.c, 1, this.b, this.d, str);
    }
}
