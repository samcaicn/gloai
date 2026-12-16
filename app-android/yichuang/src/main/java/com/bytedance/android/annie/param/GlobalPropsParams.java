package com.bytedance.android.annie.param;

import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: GlobalPropsParams.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000;\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b-\n\u0002\u0010\u000b\n\u0003\bâ\u0001\b\u0086\b\u0018\u00002\u00020\u0001Bù\u0005\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001a\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u001f\u001a\u00020 \u0012\b\b\u0002\u0010!\u001a\u00020 \u0012\b\b\u0002\u0010\"\u001a\u00020 \u0012\b\b\u0002\u0010#\u001a\u00020\u000b\u0012\b\b\u0002\u0010$\u001a\u00020\u000b\u0012\b\b\u0002\u0010%\u001a\u00020 \u0012\b\b\u0002\u0010&\u001a\u00020\u000b\u0012\b\b\u0002\u0010'\u001a\u00020\u000b\u0012\b\b\u0002\u0010(\u001a\u00020\u000b\u0012\b\b\u0002\u0010)\u001a\u00020\u000b\u0012\b\b\u0002\u0010*\u001a\u00020\u0003\u0012\b\b\u0002\u0010+\u001a\u00020\u0003\u0012\b\b\u0002\u0010,\u001a\u00020\u0003\u0012\b\b\u0002\u0010-\u001a\u00020\u0003\u0012\b\b\u0002\u0010.\u001a\u00020\u0003\u0012\b\b\u0002\u0010/\u001a\u00020\u0003\u0012\b\b\u0002\u00100\u001a\u00020\u0003\u0012\b\b\u0002\u00101\u001a\u00020\u0003\u0012\b\b\u0002\u00102\u001a\u00020\u0003\u0012\b\b\u0002\u00103\u001a\u00020 \u0012\b\b\u0002\u00104\u001a\u00020\u0003\u0012\b\b\u0002\u00105\u001a\u00020\u0003\u0012\b\b\u0002\u00106\u001a\u00020\u0003\u0012\b\b\u0002\u00107\u001a\u00020\u0003\u0012\b\b\u0002\u00108\u001a\u00020\u0003\u0012\b\b\u0002\u00109\u001a\u00020\u0003\u0012\b\b\u0002\u0010:\u001a\u00020\u0003\u0012\b\b\u0002\u0010;\u001a\u00020\u0003\u0012\b\b\u0002\u0010<\u001a\u00020\u0003\u0012\b\b\u0002\u0010=\u001a\u00020\u0003\u0012\b\b\u0002\u0010>\u001a\u00020\u0003\u0012\b\b\u0002\u0010?\u001a\u00020\u0003\u0012\b\b\u0002\u0010@\u001a\u00020\u0003\u0012\b\b\u0002\u0010A\u001a\u00020\u0003\u0012\b\b\u0002\u0010B\u001a\u00020\u0003\u0012\b\b\u0002\u0010C\u001a\u00020\u0003\u0012\b\b\u0002\u0010D\u001a\u00020\u0003\u0012\b\b\u0002\u0010E\u001a\u00020\u0003\u0012\b\b\u0002\u0010F\u001a\u00020\u0003\u0012\b\b\u0002\u0010G\u001a\u00020\u000b\u0012\b\b\u0002\u0010H\u001a\u00020\u000b\u0012\b\b\u0002\u0010I\u001a\u00020\u0003\u0012\b\b\u0002\u0010J\u001a\u00020\u0003\u0012\u0018\b\u0002\u0010K\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001a\u0012\u0018\b\u0002\u0010L\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001a\u0012\b\b\u0002\u0010M\u001a\u00020N¢\u0006\u0002\u0010OJ\n\u0010ä\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010å\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010æ\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010ç\u0001\u001a\u00020\u000bHÆ\u0003J\n\u0010è\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010é\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010ê\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010ë\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010ì\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010í\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010î\u0001\u001a\u00020\u0017HÆ\u0003J\n\u0010ï\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010ð\u0001\u001a\u00020\u0017HÆ\u0003J\u0018\u0010ñ\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001aHÆ\u0003J\n\u0010ò\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010ó\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010ô\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010õ\u0001\u001a\u00020\u000bHÆ\u0003J\n\u0010ö\u0001\u001a\u00020 HÆ\u0003J\n\u0010÷\u0001\u001a\u00020 HÆ\u0003J\n\u0010ø\u0001\u001a\u00020 HÆ\u0003J\n\u0010ù\u0001\u001a\u00020\u000bHÆ\u0003J\n\u0010ú\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010û\u0001\u001a\u00020\u000bHÆ\u0003J\n\u0010ü\u0001\u001a\u00020 HÆ\u0003J\n\u0010ý\u0001\u001a\u00020\u000bHÆ\u0003J\n\u0010þ\u0001\u001a\u00020\u000bHÆ\u0003J\n\u0010ÿ\u0001\u001a\u00020\u000bHÆ\u0003J\n\u0010\u0080\u0002\u001a\u00020\u000bHÆ\u0003J\n\u0010\u0081\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0082\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0083\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0084\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0085\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0086\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0087\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0088\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0089\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u008a\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u008b\u0002\u001a\u00020 HÆ\u0003J\n\u0010\u008c\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u008d\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u008e\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u008f\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0090\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0091\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0092\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0093\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0094\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0095\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0096\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0097\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0098\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0099\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u009a\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u009b\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u009c\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u009d\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u009e\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u009f\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010 \u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010¡\u0002\u001a\u00020\u000bHÆ\u0003J\n\u0010¢\u0002\u001a\u00020\u000bHÆ\u0003J\n\u0010£\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010¤\u0002\u001a\u00020\u0003HÆ\u0003J\u001a\u0010¥\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001aHÆ\u0003J\n\u0010¦\u0002\u001a\u00020\u0003HÆ\u0003J\u001a\u0010§\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001aHÆ\u0003J\n\u0010¨\u0002\u001a\u00020NHÆ\u0003J\n\u0010©\u0002\u001a\u00020\u000bHÆ\u0003J\n\u0010ª\u0002\u001a\u00020\u0003HÆ\u0003Jþ\u0005\u0010«\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00172\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u000b2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010\"\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020\u000b2\b\b\u0002\u0010$\u001a\u00020\u000b2\b\b\u0002\u0010%\u001a\u00020 2\b\b\u0002\u0010&\u001a\u00020\u000b2\b\b\u0002\u0010'\u001a\u00020\u000b2\b\b\u0002\u0010(\u001a\u00020\u000b2\b\b\u0002\u0010)\u001a\u00020\u000b2\b\b\u0002\u0010*\u001a\u00020\u00032\b\b\u0002\u0010+\u001a\u00020\u00032\b\b\u0002\u0010,\u001a\u00020\u00032\b\b\u0002\u0010-\u001a\u00020\u00032\b\b\u0002\u0010.\u001a\u00020\u00032\b\b\u0002\u0010/\u001a\u00020\u00032\b\b\u0002\u00100\u001a\u00020\u00032\b\b\u0002\u00101\u001a\u00020\u00032\b\b\u0002\u00102\u001a\u00020\u00032\b\b\u0002\u00103\u001a\u00020 2\b\b\u0002\u00104\u001a\u00020\u00032\b\b\u0002\u00105\u001a\u00020\u00032\b\b\u0002\u00106\u001a\u00020\u00032\b\b\u0002\u00107\u001a\u00020\u00032\b\b\u0002\u00108\u001a\u00020\u00032\b\b\u0002\u00109\u001a\u00020\u00032\b\b\u0002\u0010:\u001a\u00020\u00032\b\b\u0002\u0010;\u001a\u00020\u00032\b\b\u0002\u0010<\u001a\u00020\u00032\b\b\u0002\u0010=\u001a\u00020\u00032\b\b\u0002\u0010>\u001a\u00020\u00032\b\b\u0002\u0010?\u001a\u00020\u00032\b\b\u0002\u0010@\u001a\u00020\u00032\b\b\u0002\u0010A\u001a\u00020\u00032\b\b\u0002\u0010B\u001a\u00020\u00032\b\b\u0002\u0010C\u001a\u00020\u00032\b\b\u0002\u0010D\u001a\u00020\u00032\b\b\u0002\u0010E\u001a\u00020\u00032\b\b\u0002\u0010F\u001a\u00020\u00032\b\b\u0002\u0010G\u001a\u00020\u000b2\b\b\u0002\u0010H\u001a\u00020\u000b2\b\b\u0002\u0010I\u001a\u00020\u00032\b\b\u0002\u0010J\u001a\u00020\u00032\u0018\b\u0002\u0010K\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001a2\u0018\b\u0002\u0010L\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001a2\b\b\u0002\u0010M\u001a\u00020NHÆ\u0001J\u0015\u0010¬\u0002\u001a\u00020N2\t\u0010\u00ad\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010®\u0002\u001a\u00020\u000bHÖ\u0001J\n\u0010¯\u0002\u001a\u00020\u0003HÖ\u0001R\u001e\u0010,\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u001e\u0010D\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010Q\"\u0004\bU\u0010SR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010Q\"\u0004\bW\u0010SR\u001e\u0010\u0013\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010Q\"\u0004\bY\u0010SR\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010Q\"\u0004\b[\u0010SR\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010Q\"\u0004\b]\u0010SR\u001e\u0010@\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010Q\"\u0004\b_\u0010SR\u001e\u0010&\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u001e\u0010?\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010Q\"\u0004\be\u0010SR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010Q\"\u0004\bg\u0010SR\u001e\u0010\r\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010Q\"\u0004\bi\u0010SR\u001e\u0010I\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010Q\"\u0004\bk\u0010SR\u001e\u0010:\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010Q\"\u0004\bm\u0010SR\u001e\u0010-\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010Q\"\u0004\bo\u0010SR\u001e\u00104\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u0010Q\"\u0004\bq\u0010SR\u001e\u0010\u001c\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010Q\"\u0004\bs\u0010SR\u0016\u0010\u001d\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bt\u0010QR\u001e\u0010J\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bu\u0010Q\"\u0004\bv\u0010SR\u001e\u00102\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010Q\"\u0004\bx\u0010SR\u001e\u0010A\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\by\u0010Q\"\u0004\bz\u0010SR\u001e\u0010B\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b{\u0010Q\"\u0004\b|\u0010SR\u001e\u00108\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b}\u0010Q\"\u0004\b~\u0010SR\u001d\u0010M\u001a\u00020NX\u0086\u000e¢\u0006\u0011\n\u0000\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R \u00109\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0083\u0001\u0010Q\"\u0005\b\u0084\u0001\u0010SR \u00105\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0085\u0001\u0010Q\"\u0005\b\u0086\u0001\u0010SR \u0010\u000e\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0087\u0001\u0010Q\"\u0005\b\u0088\u0001\u0010SR0\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001f\u0010F\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000f\n\u0000\u001a\u0004\bF\u0010Q\"\u0005\b\u008d\u0001\u0010SR\u001f\u0010'\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b'\u0010a\"\u0005\b\u008e\u0001\u0010cR\u001f\u0010)\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b)\u0010a\"\u0005\b\u008f\u0001\u0010cR\u001f\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b\n\u0010a\"\u0005\b\u0090\u0001\u0010cR \u00100\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0091\u0001\u0010Q\"\u0005\b\u0092\u0001\u0010SR \u0010\f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0093\u0001\u0010Q\"\u0005\b\u0094\u0001\u0010SR \u0010\u0010\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0095\u0001\u0010Q\"\u0005\b\u0096\u0001\u0010SR \u0010=\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0097\u0001\u0010Q\"\u0005\b\u0098\u0001\u0010SR \u00106\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0099\u0001\u0010Q\"\u0005\b\u009a\u0001\u0010SR \u0010>\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009b\u0001\u0010Q\"\u0005\b\u009c\u0001\u0010SR \u0010\u000f\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009d\u0001\u0010a\"\u0005\b\u009e\u0001\u0010cR \u0010\u001b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009f\u0001\u0010Q\"\u0005\b \u0001\u0010SR \u0010\u001e\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¡\u0001\u0010a\"\u0005\b¢\u0001\u0010cR\u0017\u0010*\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\t\n\u0000\u001a\u0005\b£\u0001\u0010QR \u00107\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¤\u0001\u0010Q\"\u0005\b¥\u0001\u0010SR \u0010+\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¦\u0001\u0010Q\"\u0005\b§\u0001\u0010SR \u0010H\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¨\u0001\u0010a\"\u0005\b©\u0001\u0010cR \u0010(\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bª\u0001\u0010a\"\u0005\b«\u0001\u0010cR.\u0010K\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001aX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¬\u0001\u0010\u008a\u0001\"\u0006\b\u00ad\u0001\u0010\u008c\u0001R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0006\b°\u0001\u0010±\u0001R\"\u0010\"\u001a\u00020 8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b²\u0001\u0010³\u0001\"\u0006\b´\u0001\u0010µ\u0001R \u0010;\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¶\u0001\u0010Q\"\u0005\b·\u0001\u0010SR \u0010\u0015\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¸\u0001\u0010Q\"\u0005\b¹\u0001\u0010SR \u0010E\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bº\u0001\u0010Q\"\u0005\b»\u0001\u0010SR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¼\u0001\u0010³\u0001\"\u0006\b½\u0001\u0010µ\u0001R \u0010$\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¾\u0001\u0010a\"\u0005\b¿\u0001\u0010cR\"\u0010\u001f\u001a\u00020 8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÀ\u0001\u0010³\u0001\"\u0006\bÁ\u0001\u0010µ\u0001R \u0010#\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÂ\u0001\u0010a\"\u0005\bÃ\u0001\u0010cR \u0010\u0014\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÄ\u0001\u0010Q\"\u0005\bÅ\u0001\u0010SR \u0010\u0012\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÆ\u0001\u0010Q\"\u0005\bÇ\u0001\u0010SR\"\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÈ\u0001\u0010¯\u0001\"\u0006\bÉ\u0001\u0010±\u0001R\"\u0010%\u001a\u00020 8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÊ\u0001\u0010³\u0001\"\u0006\bË\u0001\u0010µ\u0001R.\u0010L\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001aX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÌ\u0001\u0010\u008a\u0001\"\u0006\bÍ\u0001\u0010\u008c\u0001R\"\u00103\u001a\u00020 8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÎ\u0001\u0010³\u0001\"\u0006\bÏ\u0001\u0010µ\u0001R \u0010<\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÐ\u0001\u0010Q\"\u0005\bÑ\u0001\u0010SR \u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÒ\u0001\u0010Q\"\u0005\bÓ\u0001\u0010SR \u0010\u0011\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÔ\u0001\u0010Q\"\u0005\bÕ\u0001\u0010SR \u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÖ\u0001\u0010Q\"\u0005\b×\u0001\u0010SR \u0010C\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bØ\u0001\u0010Q\"\u0005\bÙ\u0001\u0010SR \u0010/\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÚ\u0001\u0010Q\"\u0005\bÛ\u0001\u0010SR \u00101\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÜ\u0001\u0010Q\"\u0005\bÝ\u0001\u0010SR \u0010.\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÞ\u0001\u0010Q\"\u0005\bß\u0001\u0010SR \u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bà\u0001\u0010Q\"\u0005\bá\u0001\u0010SR \u0010G\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bâ\u0001\u0010a\"\u0005\bã\u0001\u0010c¨\u0006°\u0002"}, d2 = {"Lcom/bytedance/android/annie/param/GlobalPropsParams;", "", "channel", "", "aid", CJOuterPayManager.KEY_APP_NAME, "appTheme", "versionCode", "updateVersionCode", "webcastSdkVersion", "isTeenMode", "", "location", "containerID", "initTimestamp", "offline", "lynxVersion", "userID", "secUserID", "anchorID", "secAnchorID", "roomID", "settings", "Lcom/google/gson/JsonObject;", "queryItems", "injectJson", "", "openUDid", "deviceId", "devicePlatform", "orientation", "screenWidth", "", "screenHeight", "realScreenHeight", "screenWidthPx", "screenHeightPx", "statusBarHeight", "bottomBarHeight", "isNotch", "perf", "isPad", "os", "osVersion", "ac", "currentNetworkQualityInfo", "webcastLocale", "webcastGpsAccess", "language", "webcastLanguage", "deviceType", "systemFontScale", "deviceBrand", "iid", "minorStatus", "osApi", "fakeRegion", "hostAbi", "cpuSupport64", "resolution", "ts", "manifestVersionCode", "oaid", "cdid", "appType", "dpi", "effectChannel", "versionName", "addressBookAccess", "rticket", "isAndroidPad", "webcastVersion", "padOptType", "containerName", "deviceScore", "prefetchData", "storageData", "fromCache", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonObject;Lcom/google/gson/JsonObject;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IFFFIIFIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Z)V", "getAc", "()Ljava/lang/String;", "setAc", "(Ljava/lang/String;)V", "getAddressBookAccess", "setAddressBookAccess", "getAid", "setAid", "getAnchorID", "setAnchorID", "getAppName", "setAppName", "getAppTheme", "setAppTheme", "getAppType", "setAppType", "getBottomBarHeight", "()I", "setBottomBarHeight", "(I)V", "getCdid", "setCdid", "getChannel", "setChannel", "getContainerID", "setContainerID", "getContainerName", "setContainerName", "getCpuSupport64", "setCpuSupport64", "getCurrentNetworkQualityInfo", "setCurrentNetworkQualityInfo", "getDeviceBrand", "setDeviceBrand", "getDeviceId", "setDeviceId", "getDevicePlatform", "getDeviceScore", "setDeviceScore", "getDeviceType", "setDeviceType", "getDpi", "setDpi", "getEffectChannel", "setEffectChannel", "getFakeRegion", "setFakeRegion", "getFromCache", "()Z", "setFromCache", "(Z)V", "getHostAbi", "setHostAbi", "getIid", "setIid", "getInitTimestamp", "setInitTimestamp", "getInjectJson", "()Ljava/util/Map;", "setInjectJson", "(Ljava/util/Map;)V", "setAndroidPad", "setNotch", "setPad", "setTeenMode", "getLanguage", "setLanguage", "getLocation", "setLocation", "getLynxVersion", "setLynxVersion", "getManifestVersionCode", "setManifestVersionCode", "getMinorStatus", "setMinorStatus", "getOaid", "setOaid", "getOffline", "setOffline", "getOpenUDid", "setOpenUDid", "getOrientation", "setOrientation", "getOs", "getOsApi", "setOsApi", "getOsVersion", "setOsVersion", "getPadOptType", "setPadOptType", "getPerf", "setPerf", "getPrefetchData", "setPrefetchData", "getQueryItems", "()Lcom/google/gson/JsonObject;", "setQueryItems", "(Lcom/google/gson/JsonObject;)V", "getRealScreenHeight", "()F", "setRealScreenHeight", "(F)V", "getResolution", "setResolution", "getRoomID", "setRoomID", "getRticket", "setRticket", "getScreenHeight", "setScreenHeight", "getScreenHeightPx", "setScreenHeightPx", "getScreenWidth", "setScreenWidth", "getScreenWidthPx", "setScreenWidthPx", "getSecAnchorID", "setSecAnchorID", "getSecUserID", "setSecUserID", "getSettings", "setSettings", "getStatusBarHeight", "setStatusBarHeight", "getStorageData", "setStorageData", "getSystemFontScale", "setSystemFontScale", "getTs", "setTs", "getUpdateVersionCode", "setUpdateVersionCode", "getUserID", "setUserID", "getVersionCode", "setVersionCode", "getVersionName", "setVersionName", "getWebcastGpsAccess", "setWebcastGpsAccess", "getWebcastLanguage", "setWebcastLanguage", "getWebcastLocale", "setWebcastLocale", "getWebcastSdkVersion", "setWebcastSdkVersion", "getWebcastVersion", "setWebcastVersion", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component4", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "component47", "component48", "component49", "component5", "component50", "component51", "component52", "component53", "component54", "component55", "component56", "component57", "component58", "component59", "component6", "component60", "component61", "component62", "component63", "component64", "component65", "component66", "component67", "component68", "component69", "component7", "component70", "component71", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.g.i, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class GlobalPropsParams {

    /* renamed from: A, reason: from toString */
    @SerializedName("screenHeight")
    private float screenHeight;

    /* renamed from: B, reason: from toString */
    @SerializedName("realScreenHeight")
    private float realScreenHeight;

    /* renamed from: C, reason: from toString */
    @SerializedName("screenWidthPx")
    private int screenWidthPx;

    /* renamed from: D, reason: from toString */
    @SerializedName("screenHeightPx")
    private int screenHeightPx;

    /* renamed from: E, reason: from toString */
    @SerializedName("status_bar_height")
    private float statusBarHeight;

    /* renamed from: F, reason: from toString */
    @SerializedName("bottom_bar_height")
    private int bottomBarHeight;

    /* renamed from: G, reason: from toString */
    @SerializedName("is_notch")
    private int isNotch;

    /* renamed from: H, reason: from toString */
    @SerializedName("perf")
    private int perf;

    /* renamed from: I, reason: from toString */
    @SerializedName("is_pad")
    private int isPad;

    /* renamed from: J, reason: from toString */
    @SerializedName("os")
    private final String os;

    /* renamed from: K, reason: from toString */
    @SerializedName("os_version")
    private String osVersion;

    /* renamed from: L, reason: from toString */
    @SerializedName("ac")
    private String ac;

    /* renamed from: M, reason: from toString */
    @SerializedName("current_network_quality_info")
    private String currentNetworkQualityInfo;

    /* renamed from: N, reason: from toString */
    @SerializedName("webcast_locale")
    private String webcastLocale;

    /* renamed from: O, reason: from toString */
    @SerializedName("webcast_gps_access")
    private String webcastGpsAccess;

    /* renamed from: P, reason: from toString */
    @SerializedName("language")
    private String language;

    /* renamed from: Q, reason: from toString */
    @SerializedName("webcast_language")
    private String webcastLanguage;

    /* renamed from: R, reason: from toString */
    @SerializedName("device_type")
    private String deviceType;

    /* renamed from: S, reason: from toString */
    @SerializedName("systemFontScale")
    private float systemFontScale;

    /* renamed from: T, reason: from toString */
    @SerializedName("device_brand")
    private String deviceBrand;

    /* renamed from: U, reason: from toString */
    @SerializedName("iid")
    private String iid;

    /* renamed from: V, reason: from toString */
    @SerializedName("minor_status")
    private String minorStatus;

    /* renamed from: W, reason: from toString */
    @SerializedName("os_api")
    private String osApi;

    /* renamed from: X, reason: from toString */
    @SerializedName("fake_region")
    private String fakeRegion;

    /* renamed from: Y, reason: from toString */
    @SerializedName("host_abi")
    private String hostAbi;

    /* renamed from: Z, reason: from toString */
    @SerializedName("cpu_support64")
    private String cpuSupport64;

    /* renamed from: a, reason: collision with root package name and from toString */
    @SerializedName("channel")
    private String channel;

    /* renamed from: aa, reason: from toString */
    @SerializedName("resolution")
    private String resolution;

    /* renamed from: ab, reason: from toString */
    @SerializedName("ts")
    private String ts;

    /* renamed from: ac, reason: from kotlin metadata and from toString */
    @SerializedName("manifest_version_code")
    private String manifestVersionCode;

    /* renamed from: ad, reason: from toString */
    @SerializedName("oaid")
    private String oaid;

    /* renamed from: ae, reason: from toString */
    @SerializedName("cdid")
    private String cdid;

    /* renamed from: af, reason: from toString */
    @SerializedName("app_type")
    private String appType;

    /* renamed from: ag, reason: from toString */
    @SerializedName("dpi")
    private String dpi;

    /* renamed from: ah, reason: from toString */
    @SerializedName("effect_channel")
    private String effectChannel;

    /* renamed from: ai, reason: from toString */
    @SerializedName("version_name")
    private String versionName;

    /* renamed from: aj, reason: from toString */
    @SerializedName("address_book_access")
    private String addressBookAccess;

    /* renamed from: ak, reason: from toString */
    @SerializedName("_rticket")
    private String rticket;

    /* renamed from: al, reason: from toString */
    @SerializedName("is_android_pad")
    private String isAndroidPad;

    /* renamed from: am, reason: from toString */
    @SerializedName("webcast_version")
    private int webcastVersion;

    /* renamed from: an, reason: from toString */
    @SerializedName("pad_opt_type")
    private int padOptType;

    /* renamed from: ao, reason: from toString */
    @SerializedName("container_name")
    private String containerName;

    /* renamed from: ap, reason: from toString */
    @SerializedName("device_score")
    private String deviceScore;

    /* renamed from: aq, reason: from toString */
    private transient Map<String, ? extends Object> prefetchData;

    /* renamed from: ar, reason: from toString */
    private transient Map<String, ? extends Object> storageData;

    /* renamed from: as, reason: from toString */
    private transient boolean fromCache;

    /* renamed from: b, reason: collision with root package name and from toString */
    @SerializedName("aid")
    private String aid;

    /* renamed from: c, reason: collision with root package name and from toString */
    @SerializedName("app_name")
    private String appName;

    /* renamed from: d, reason: from toString */
    @SerializedName("appTheme")
    private String appTheme;

    /* renamed from: e, reason: from toString */
    @SerializedName("version_code")
    private String versionCode;

    /* renamed from: f, reason: from toString */
    @SerializedName("update_version_code")
    private String updateVersionCode;

    /* renamed from: g, reason: from toString */
    @SerializedName("webcast_sdk_version")
    private String webcastSdkVersion;

    /* renamed from: h, reason: from toString */
    @SerializedName("isTeenMode")
    private int isTeenMode;

    /* renamed from: i, reason: from toString */
    @SerializedName("location")
    private String location;

    /* renamed from: j, reason: from toString */
    @SerializedName("containerID")
    private String containerID;

    /* renamed from: k, reason: from toString */
    @SerializedName("initTimestamp")
    private String initTimestamp;

    /* renamed from: l, reason: from toString */
    @SerializedName("offline")
    private int offline;

    /* renamed from: m, reason: from toString */
    @SerializedName("lynx_version")
    private String lynxVersion;

    /* renamed from: n, reason: from toString */
    @SerializedName("user_id")
    private String userID;

    /* renamed from: o, reason: from toString */
    @SerializedName("sec_user_id")
    private String secUserID;

    /* renamed from: p, reason: from toString */
    @SerializedName("anchor_id")
    private String anchorID;

    /* renamed from: q, reason: from toString */
    @SerializedName("sec_anchor_id")
    private String secAnchorID;

    /* renamed from: r, reason: from toString */
    @SerializedName("room_id")
    private String roomID;

    /* renamed from: s, reason: from toString */
    @SerializedName("settings")
    private JsonObject settings;

    /* renamed from: t, reason: from toString */
    @SerializedName("queryItems")
    private JsonObject queryItems;

    /* renamed from: u, reason: from toString */
    @SerializedName("inject_json")
    private Map<String, ? extends Object> injectJson;

    /* renamed from: v, reason: from toString */
    @SerializedName("openudid")
    private String openUDid;

    /* renamed from: w, reason: from toString */
    @SerializedName("device_id")
    private String deviceId;

    /* renamed from: x, reason: from toString */
    @SerializedName("device_platform")
    private final String devicePlatform;

    /* renamed from: y, reason: from toString */
    @SerializedName("orientation")
    private int orientation;

    /* renamed from: z, reason: from toString */
    @SerializedName("screenWidth")
    private float screenWidth;

    public GlobalPropsParams() {
        this(null, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0.0f, 0.0f, 0.0f, 0, 0, 0.0f, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, 0.0f, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, null, null, null, null, false, -1, -1, 127, null);
    }

    public final GlobalPropsParams a(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8, String str9, String str10, int i2, String str11, String str12, String str13, String str14, String str15, String str16, JsonObject jsonObject, JsonObject jsonObject2, Map<String, ? extends Object> map, String str17, String str18, String str19, int i3, float f, float f2, float f3, int i4, int i5, float f4, int i6, int i7, int i8, int i9, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, float f5, String str29, String str30, String str31, String str32, String str33, String str34, String str35, String str36, String str37, String str38, String str39, String str40, String str41, String str42, String str43, String str44, String str45, String str46, String str47, int i10, int i11, String str48, String str49, Map<String, ? extends Object> map2, Map<String, ? extends Object> map3, boolean z) {
        Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Map map5 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
        Map map6 = (Map) ZeusTransformUtils.wrapperContextForParams(map3, Map.class, "com.byted.broadcast.lite");
        l.d(str, "channel");
        l.d(str2, "aid");
        l.d(str3, CJOuterPayManager.KEY_APP_NAME);
        l.d(str4, "appTheme");
        l.d(str5, "versionCode");
        l.d(str6, "updateVersionCode");
        l.d(str7, "webcastSdkVersion");
        l.d(str8, "location");
        l.d(str9, "containerID");
        l.d(str10, "initTimestamp");
        l.d(str11, "lynxVersion");
        l.d(str12, "userID");
        l.d(str13, "secUserID");
        l.d(str14, "anchorID");
        l.d(str15, "secAnchorID");
        l.d(str16, "roomID");
        l.d(jsonObject, "settings");
        l.d(jsonObject2, "queryItems");
        l.d(map4, "injectJson");
        l.d(str17, "openUDid");
        l.d(str18, "deviceId");
        l.d(str19, "devicePlatform");
        l.d(str20, "os");
        l.d(str21, "osVersion");
        l.d(str22, "ac");
        l.d(str23, "currentNetworkQualityInfo");
        l.d(str24, "webcastLocale");
        l.d(str25, "webcastGpsAccess");
        l.d(str26, "language");
        l.d(str27, "webcastLanguage");
        l.d(str28, "deviceType");
        l.d(str29, "deviceBrand");
        l.d(str30, "iid");
        l.d(str31, "minorStatus");
        l.d(str32, "osApi");
        l.d(str33, "fakeRegion");
        l.d(str34, "hostAbi");
        l.d(str35, "cpuSupport64");
        l.d(str36, "resolution");
        l.d(str37, "ts");
        l.d(str38, "manifestVersionCode");
        l.d(str39, "oaid");
        l.d(str40, "cdid");
        l.d(str41, "appType");
        l.d(str42, "dpi");
        l.d(str43, "effectChannel");
        l.d(str44, "versionName");
        l.d(str45, "addressBookAccess");
        l.d(str46, "rticket");
        l.d(str47, "isAndroidPad");
        l.d(str48, "containerName");
        l.d(str49, "deviceScore");
        return new GlobalPropsParams(str, str2, str3, str4, str5, str6, str7, i, str8, str9, str10, i2, str11, str12, str13, str14, str15, str16, jsonObject, jsonObject2, map4, str17, str18, str19, i3, f, f2, f3, i4, i5, f4, i6, i7, i8, i9, str20, str21, str22, str23, str24, str25, str26, str27, str28, f5, str29, str30, str31, str32, str33, str34, str35, str36, str37, str38, str39, str40, str41, str42, str43, str44, str45, str46, str47, i10, i11, str48, str49, map5, map6, z);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, GlobalPropsParams.class)) {
            return false;
        }
        GlobalPropsParams globalPropsParams = (GlobalPropsParams) ZeusTransformUtils.preCheckCast(other, GlobalPropsParams.class, "com.byted.broadcast.lite");
        return l.a(this.channel, globalPropsParams.channel) && l.a(this.aid, globalPropsParams.aid) && l.a(this.appName, globalPropsParams.appName) && l.a(this.appTheme, globalPropsParams.appTheme) && l.a(this.versionCode, globalPropsParams.versionCode) && l.a(this.updateVersionCode, globalPropsParams.updateVersionCode) && l.a(this.webcastSdkVersion, globalPropsParams.webcastSdkVersion) && this.isTeenMode == globalPropsParams.isTeenMode && l.a(this.location, globalPropsParams.location) && l.a(this.containerID, globalPropsParams.containerID) && l.a(this.initTimestamp, globalPropsParams.initTimestamp) && this.offline == globalPropsParams.offline && l.a(this.lynxVersion, globalPropsParams.lynxVersion) && l.a(this.userID, globalPropsParams.userID) && l.a(this.secUserID, globalPropsParams.secUserID) && l.a(this.anchorID, globalPropsParams.anchorID) && l.a(this.secAnchorID, globalPropsParams.secAnchorID) && l.a(this.roomID, globalPropsParams.roomID) && l.a(this.settings, globalPropsParams.settings) && l.a(this.queryItems, globalPropsParams.queryItems) && l.a(this.injectJson, globalPropsParams.injectJson) && l.a(this.openUDid, globalPropsParams.openUDid) && l.a(this.deviceId, globalPropsParams.deviceId) && l.a(this.devicePlatform, globalPropsParams.devicePlatform) && this.orientation == globalPropsParams.orientation && Float.compare(this.screenWidth, globalPropsParams.screenWidth) == 0 && Float.compare(this.screenHeight, globalPropsParams.screenHeight) == 0 && Float.compare(this.realScreenHeight, globalPropsParams.realScreenHeight) == 0 && this.screenWidthPx == globalPropsParams.screenWidthPx && this.screenHeightPx == globalPropsParams.screenHeightPx && Float.compare(this.statusBarHeight, globalPropsParams.statusBarHeight) == 0 && this.bottomBarHeight == globalPropsParams.bottomBarHeight && this.isNotch == globalPropsParams.isNotch && this.perf == globalPropsParams.perf && this.isPad == globalPropsParams.isPad && l.a(this.os, globalPropsParams.os) && l.a(this.osVersion, globalPropsParams.osVersion) && l.a(this.ac, globalPropsParams.ac) && l.a(this.currentNetworkQualityInfo, globalPropsParams.currentNetworkQualityInfo) && l.a(this.webcastLocale, globalPropsParams.webcastLocale) && l.a(this.webcastGpsAccess, globalPropsParams.webcastGpsAccess) && l.a(this.language, globalPropsParams.language) && l.a(this.webcastLanguage, globalPropsParams.webcastLanguage) && l.a(this.deviceType, globalPropsParams.deviceType) && Float.compare(this.systemFontScale, globalPropsParams.systemFontScale) == 0 && l.a(this.deviceBrand, globalPropsParams.deviceBrand) && l.a(this.iid, globalPropsParams.iid) && l.a(this.minorStatus, globalPropsParams.minorStatus) && l.a(this.osApi, globalPropsParams.osApi) && l.a(this.fakeRegion, globalPropsParams.fakeRegion) && l.a(this.hostAbi, globalPropsParams.hostAbi) && l.a(this.cpuSupport64, globalPropsParams.cpuSupport64) && l.a(this.resolution, globalPropsParams.resolution) && l.a(this.ts, globalPropsParams.ts) && l.a(this.manifestVersionCode, globalPropsParams.manifestVersionCode) && l.a(this.oaid, globalPropsParams.oaid) && l.a(this.cdid, globalPropsParams.cdid) && l.a(this.appType, globalPropsParams.appType) && l.a(this.dpi, globalPropsParams.dpi) && l.a(this.effectChannel, globalPropsParams.effectChannel) && l.a(this.versionName, globalPropsParams.versionName) && l.a(this.addressBookAccess, globalPropsParams.addressBookAccess) && l.a(this.rticket, globalPropsParams.rticket) && l.a(this.isAndroidPad, globalPropsParams.isAndroidPad) && this.webcastVersion == globalPropsParams.webcastVersion && this.padOptType == globalPropsParams.padOptType && l.a(this.containerName, globalPropsParams.containerName) && l.a(this.deviceScore, globalPropsParams.deviceScore) && l.a(this.prefetchData, globalPropsParams.prefetchData) && l.a(this.storageData, globalPropsParams.storageData) && this.fromCache == globalPropsParams.fromCache;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        String str = this.channel;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.aid;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.appName;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.appTheme;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.versionCode;
        int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.updateVersionCode;
        int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.webcastSdkVersion;
        int hashCode7 = (((hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.isTeenMode) * 31;
        String str8 = this.location;
        int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.containerID;
        int hashCode9 = (hashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.initTimestamp;
        int hashCode10 = (((hashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31) + this.offline) * 31;
        String str11 = this.lynxVersion;
        int hashCode11 = (hashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31;
        String str12 = this.userID;
        int hashCode12 = (hashCode11 + (str12 != null ? str12.hashCode() : 0)) * 31;
        String str13 = this.secUserID;
        int hashCode13 = (hashCode12 + (str13 != null ? str13.hashCode() : 0)) * 31;
        String str14 = this.anchorID;
        int hashCode14 = (hashCode13 + (str14 != null ? str14.hashCode() : 0)) * 31;
        String str15 = this.secAnchorID;
        int hashCode15 = (hashCode14 + (str15 != null ? str15.hashCode() : 0)) * 31;
        String str16 = this.roomID;
        int hashCode16 = (hashCode15 + (str16 != null ? str16.hashCode() : 0)) * 31;
        JsonObject jsonObject = this.settings;
        int hashCode17 = (hashCode16 + (jsonObject != null ? jsonObject.hashCode() : 0)) * 31;
        JsonObject jsonObject2 = this.queryItems;
        int hashCode18 = (hashCode17 + (jsonObject2 != null ? jsonObject2.hashCode() : 0)) * 31;
        Map<String, ? extends Object> map = this.injectJson;
        int hashCode19 = (hashCode18 + (map != null ? map.hashCode() : 0)) * 31;
        String str17 = this.openUDid;
        int hashCode20 = (hashCode19 + (str17 != null ? str17.hashCode() : 0)) * 31;
        String str18 = this.deviceId;
        int hashCode21 = (hashCode20 + (str18 != null ? str18.hashCode() : 0)) * 31;
        String str19 = this.devicePlatform;
        int hashCode22 = (((((((((((((((((((((((hashCode21 + (str19 != null ? str19.hashCode() : 0)) * 31) + this.orientation) * 31) + Float.floatToIntBits(this.screenWidth)) * 31) + Float.floatToIntBits(this.screenHeight)) * 31) + Float.floatToIntBits(this.realScreenHeight)) * 31) + this.screenWidthPx) * 31) + this.screenHeightPx) * 31) + Float.floatToIntBits(this.statusBarHeight)) * 31) + this.bottomBarHeight) * 31) + this.isNotch) * 31) + this.perf) * 31) + this.isPad) * 31;
        String str20 = this.os;
        int hashCode23 = (hashCode22 + (str20 != null ? str20.hashCode() : 0)) * 31;
        String str21 = this.osVersion;
        int hashCode24 = (hashCode23 + (str21 != null ? str21.hashCode() : 0)) * 31;
        String str22 = this.ac;
        int hashCode25 = (hashCode24 + (str22 != null ? str22.hashCode() : 0)) * 31;
        String str23 = this.currentNetworkQualityInfo;
        int hashCode26 = (hashCode25 + (str23 != null ? str23.hashCode() : 0)) * 31;
        String str24 = this.webcastLocale;
        int hashCode27 = (hashCode26 + (str24 != null ? str24.hashCode() : 0)) * 31;
        String str25 = this.webcastGpsAccess;
        int hashCode28 = (hashCode27 + (str25 != null ? str25.hashCode() : 0)) * 31;
        String str26 = this.language;
        int hashCode29 = (hashCode28 + (str26 != null ? str26.hashCode() : 0)) * 31;
        String str27 = this.webcastLanguage;
        int hashCode30 = (hashCode29 + (str27 != null ? str27.hashCode() : 0)) * 31;
        String str28 = this.deviceType;
        int hashCode31 = (((hashCode30 + (str28 != null ? str28.hashCode() : 0)) * 31) + Float.floatToIntBits(this.systemFontScale)) * 31;
        String str29 = this.deviceBrand;
        int hashCode32 = (hashCode31 + (str29 != null ? str29.hashCode() : 0)) * 31;
        String str30 = this.iid;
        int hashCode33 = (hashCode32 + (str30 != null ? str30.hashCode() : 0)) * 31;
        String str31 = this.minorStatus;
        int hashCode34 = (hashCode33 + (str31 != null ? str31.hashCode() : 0)) * 31;
        String str32 = this.osApi;
        int hashCode35 = (hashCode34 + (str32 != null ? str32.hashCode() : 0)) * 31;
        String str33 = this.fakeRegion;
        int hashCode36 = (hashCode35 + (str33 != null ? str33.hashCode() : 0)) * 31;
        String str34 = this.hostAbi;
        int hashCode37 = (hashCode36 + (str34 != null ? str34.hashCode() : 0)) * 31;
        String str35 = this.cpuSupport64;
        int hashCode38 = (hashCode37 + (str35 != null ? str35.hashCode() : 0)) * 31;
        String str36 = this.resolution;
        int hashCode39 = (hashCode38 + (str36 != null ? str36.hashCode() : 0)) * 31;
        String str37 = this.ts;
        int hashCode40 = (hashCode39 + (str37 != null ? str37.hashCode() : 0)) * 31;
        String str38 = this.manifestVersionCode;
        int hashCode41 = (hashCode40 + (str38 != null ? str38.hashCode() : 0)) * 31;
        String str39 = this.oaid;
        int hashCode42 = (hashCode41 + (str39 != null ? str39.hashCode() : 0)) * 31;
        String str40 = this.cdid;
        int hashCode43 = (hashCode42 + (str40 != null ? str40.hashCode() : 0)) * 31;
        String str41 = this.appType;
        int hashCode44 = (hashCode43 + (str41 != null ? str41.hashCode() : 0)) * 31;
        String str42 = this.dpi;
        int hashCode45 = (hashCode44 + (str42 != null ? str42.hashCode() : 0)) * 31;
        String str43 = this.effectChannel;
        int hashCode46 = (hashCode45 + (str43 != null ? str43.hashCode() : 0)) * 31;
        String str44 = this.versionName;
        int hashCode47 = (hashCode46 + (str44 != null ? str44.hashCode() : 0)) * 31;
        String str45 = this.addressBookAccess;
        int hashCode48 = (hashCode47 + (str45 != null ? str45.hashCode() : 0)) * 31;
        String str46 = this.rticket;
        int hashCode49 = (hashCode48 + (str46 != null ? str46.hashCode() : 0)) * 31;
        String str47 = this.isAndroidPad;
        int hashCode50 = (((((hashCode49 + (str47 != null ? str47.hashCode() : 0)) * 31) + this.webcastVersion) * 31) + this.padOptType) * 31;
        String str48 = this.containerName;
        int hashCode51 = (hashCode50 + (str48 != null ? str48.hashCode() : 0)) * 31;
        String str49 = this.deviceScore;
        int hashCode52 = (hashCode51 + (str49 != null ? str49.hashCode() : 0)) * 31;
        Map<String, ? extends Object> map2 = this.prefetchData;
        int hashCode53 = (hashCode52 + (map2 != null ? map2.hashCode() : 0)) * 31;
        Map<String, ? extends Object> map3 = this.storageData;
        int hashCode54 = (hashCode53 + (map3 != null ? map3.hashCode() : 0)) * 31;
        boolean z = this.fromCache;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return hashCode54 + i;
    }

    public String toString() {
        return "GlobalPropsParams(channel=" + this.channel + ", aid=" + this.aid + ", appName=" + this.appName + ", appTheme=" + this.appTheme + ", versionCode=" + this.versionCode + ", updateVersionCode=" + this.updateVersionCode + ", webcastSdkVersion=" + this.webcastSdkVersion + ", isTeenMode=" + this.isTeenMode + ", location=" + this.location + ", containerID=" + this.containerID + ", initTimestamp=" + this.initTimestamp + ", offline=" + this.offline + ", lynxVersion=" + this.lynxVersion + ", userID=" + this.userID + ", secUserID=" + this.secUserID + ", anchorID=" + this.anchorID + ", secAnchorID=" + this.secAnchorID + ", roomID=" + this.roomID + ", settings=" + this.settings + ", queryItems=" + this.queryItems + ", injectJson=" + this.injectJson + ", openUDid=" + this.openUDid + ", deviceId=" + this.deviceId + ", devicePlatform=" + this.devicePlatform + ", orientation=" + this.orientation + ", screenWidth=" + this.screenWidth + ", screenHeight=" + this.screenHeight + ", realScreenHeight=" + this.realScreenHeight + ", screenWidthPx=" + this.screenWidthPx + ", screenHeightPx=" + this.screenHeightPx + ", statusBarHeight=" + this.statusBarHeight + ", bottomBarHeight=" + this.bottomBarHeight + ", isNotch=" + this.isNotch + ", perf=" + this.perf + ", isPad=" + this.isPad + ", os=" + this.os + ", osVersion=" + this.osVersion + ", ac=" + this.ac + ", currentNetworkQualityInfo=" + this.currentNetworkQualityInfo + ", webcastLocale=" + this.webcastLocale + ", webcastGpsAccess=" + this.webcastGpsAccess + ", language=" + this.language + ", webcastLanguage=" + this.webcastLanguage + ", deviceType=" + this.deviceType + ", systemFontScale=" + this.systemFontScale + ", deviceBrand=" + this.deviceBrand + ", iid=" + this.iid + ", minorStatus=" + this.minorStatus + ", osApi=" + this.osApi + ", fakeRegion=" + this.fakeRegion + ", hostAbi=" + this.hostAbi + ", cpuSupport64=" + this.cpuSupport64 + ", resolution=" + this.resolution + ", ts=" + this.ts + ", manifestVersionCode=" + this.manifestVersionCode + ", oaid=" + this.oaid + ", cdid=" + this.cdid + ", appType=" + this.appType + ", dpi=" + this.dpi + ", effectChannel=" + this.effectChannel + ", versionName=" + this.versionName + ", addressBookAccess=" + this.addressBookAccess + ", rticket=" + this.rticket + ", isAndroidPad=" + this.isAndroidPad + ", webcastVersion=" + this.webcastVersion + ", padOptType=" + this.padOptType + ", containerName=" + this.containerName + ", deviceScore=" + this.deviceScore + ", prefetchData=" + this.prefetchData + ", storageData=" + this.storageData + ", fromCache=" + this.fromCache + ")";
    }

    public GlobalPropsParams(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8, String str9, String str10, int i2, String str11, String str12, String str13, String str14, String str15, String str16, JsonObject jsonObject, JsonObject jsonObject2, Map<String, ? extends Object> map, String str17, String str18, String str19, int i3, float f, float f2, float f3, int i4, int i5, float f4, int i6, int i7, int i8, int i9, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, float f5, String str29, String str30, String str31, String str32, String str33, String str34, String str35, String str36, String str37, String str38, String str39, String str40, String str41, String str42, String str43, String str44, String str45, String str46, String str47, int i10, int i11, String str48, String str49, Map<String, ? extends Object> map2, Map<String, ? extends Object> map3, boolean z) {
        Map<String, ? extends Object> map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Map<String, ? extends Object> map5 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
        Map<String, ? extends Object> map6 = (Map) ZeusTransformUtils.wrapperContextForParams(map3, Map.class, "com.byted.broadcast.lite");
        l.d(str, "channel");
        l.d(str2, "aid");
        l.d(str3, CJOuterPayManager.KEY_APP_NAME);
        l.d(str4, "appTheme");
        l.d(str5, "versionCode");
        l.d(str6, "updateVersionCode");
        l.d(str7, "webcastSdkVersion");
        l.d(str8, "location");
        l.d(str9, "containerID");
        l.d(str10, "initTimestamp");
        l.d(str11, "lynxVersion");
        l.d(str12, "userID");
        l.d(str13, "secUserID");
        l.d(str14, "anchorID");
        l.d(str15, "secAnchorID");
        l.d(str16, "roomID");
        l.d(jsonObject, "settings");
        l.d(jsonObject2, "queryItems");
        l.d(map4, "injectJson");
        l.d(str17, "openUDid");
        l.d(str18, "deviceId");
        l.d(str19, "devicePlatform");
        l.d(str20, "os");
        l.d(str21, "osVersion");
        l.d(str22, "ac");
        l.d(str23, "currentNetworkQualityInfo");
        l.d(str24, "webcastLocale");
        l.d(str25, "webcastGpsAccess");
        l.d(str26, "language");
        l.d(str27, "webcastLanguage");
        l.d(str28, "deviceType");
        l.d(str29, "deviceBrand");
        l.d(str30, "iid");
        l.d(str31, "minorStatus");
        l.d(str32, "osApi");
        l.d(str33, "fakeRegion");
        l.d(str34, "hostAbi");
        l.d(str35, "cpuSupport64");
        l.d(str36, "resolution");
        l.d(str37, "ts");
        l.d(str38, "manifestVersionCode");
        l.d(str39, "oaid");
        l.d(str40, "cdid");
        l.d(str41, "appType");
        l.d(str42, "dpi");
        l.d(str43, "effectChannel");
        l.d(str44, "versionName");
        l.d(str45, "addressBookAccess");
        l.d(str46, "rticket");
        l.d(str47, "isAndroidPad");
        l.d(str48, "containerName");
        l.d(str49, "deviceScore");
        this.channel = str;
        this.aid = str2;
        this.appName = str3;
        this.appTheme = str4;
        this.versionCode = str5;
        this.updateVersionCode = str6;
        this.webcastSdkVersion = str7;
        this.isTeenMode = i;
        this.location = str8;
        this.containerID = str9;
        this.initTimestamp = str10;
        this.offline = i2;
        this.lynxVersion = str11;
        this.userID = str12;
        this.secUserID = str13;
        this.anchorID = str14;
        this.secAnchorID = str15;
        this.roomID = str16;
        this.settings = jsonObject;
        this.queryItems = jsonObject2;
        this.injectJson = map4;
        this.openUDid = str17;
        this.deviceId = str18;
        this.devicePlatform = str19;
        this.orientation = i3;
        this.screenWidth = f;
        this.screenHeight = f2;
        this.realScreenHeight = f3;
        this.screenWidthPx = i4;
        this.screenHeightPx = i5;
        this.statusBarHeight = f4;
        this.bottomBarHeight = i6;
        this.isNotch = i7;
        this.perf = i8;
        this.isPad = i9;
        this.os = str20;
        this.osVersion = str21;
        this.ac = str22;
        this.currentNetworkQualityInfo = str23;
        this.webcastLocale = str24;
        this.webcastGpsAccess = str25;
        this.language = str26;
        this.webcastLanguage = str27;
        this.deviceType = str28;
        this.systemFontScale = f5;
        this.deviceBrand = str29;
        this.iid = str30;
        this.minorStatus = str31;
        this.osApi = str32;
        this.fakeRegion = str33;
        this.hostAbi = str34;
        this.cpuSupport64 = str35;
        this.resolution = str36;
        this.ts = str37;
        this.manifestVersionCode = str38;
        this.oaid = str39;
        this.cdid = str40;
        this.appType = str41;
        this.dpi = str42;
        this.effectChannel = str43;
        this.versionName = str44;
        this.addressBookAccess = str45;
        this.rticket = str46;
        this.isAndroidPad = str47;
        this.webcastVersion = i10;
        this.padOptType = i11;
        this.containerName = str48;
        this.deviceScore = str49;
        this.prefetchData = map5;
        this.storageData = map6;
        this.fromCache = z;
    }

    public final void a(String str) {
        l.d(str, "<set-?>");
        this.channel = str;
    }

    public final void b(String str) {
        l.d(str, "<set-?>");
        this.aid = str;
    }

    public final void c(String str) {
        l.d(str, "<set-?>");
        this.appName = str;
    }

    public final void d(String str) {
        l.d(str, "<set-?>");
        this.appTheme = str;
    }

    public final void e(String str) {
        l.d(str, "<set-?>");
        this.versionCode = str;
    }

    public final void f(String str) {
        l.d(str, "<set-?>");
        this.updateVersionCode = str;
    }

    public final void g(String str) {
        l.d(str, "<set-?>");
        this.webcastSdkVersion = str;
    }

    public final void a(int i) {
        this.isTeenMode = i;
    }

    public final void h(String str) {
        l.d(str, "<set-?>");
        this.location = str;
    }

    public final void i(String str) {
        l.d(str, "<set-?>");
        this.containerID = str;
    }

    public final void j(String str) {
        l.d(str, "<set-?>");
        this.initTimestamp = str;
    }

    public final void b(int i) {
        this.offline = i;
    }

    public final void k(String str) {
        l.d(str, "<set-?>");
        this.lynxVersion = str;
    }

    public final void l(String str) {
        l.d(str, "<set-?>");
        this.userID = str;
    }

    public final void m(String str) {
        l.d(str, "<set-?>");
        this.secUserID = str;
    }

    public final void n(String str) {
        l.d(str, "<set-?>");
        this.anchorID = str;
    }

    public final void o(String str) {
        l.d(str, "<set-?>");
        this.secAnchorID = str;
    }

    public final void p(String str) {
        l.d(str, "<set-?>");
        this.roomID = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ GlobalPropsParams(java.lang.String r71, java.lang.String r72, java.lang.String r73, java.lang.String r74, java.lang.String r75, java.lang.String r76, java.lang.String r77, int r78, java.lang.String r79, java.lang.String r80, java.lang.String r81, int r82, java.lang.String r83, java.lang.String r84, java.lang.String r85, java.lang.String r86, java.lang.String r87, java.lang.String r88, com.google.gson.JsonObject r89, com.google.gson.JsonObject r90, java.util.Map r91, java.lang.String r92, java.lang.String r93, java.lang.String r94, int r95, float r96, float r97, float r98, int r99, int r100, float r101, int r102, int r103, int r104, int r105, java.lang.String r106, java.lang.String r107, java.lang.String r108, java.lang.String r109, java.lang.String r110, java.lang.String r111, java.lang.String r112, java.lang.String r113, java.lang.String r114, float r115, java.lang.String r116, java.lang.String r117, java.lang.String r118, java.lang.String r119, java.lang.String r120, java.lang.String r121, java.lang.String r122, java.lang.String r123, java.lang.String r124, java.lang.String r125, java.lang.String r126, java.lang.String r127, java.lang.String r128, java.lang.String r129, java.lang.String r130, java.lang.String r131, java.lang.String r132, java.lang.String r133, java.lang.String r134, int r135, int r136, java.lang.String r137, java.lang.String r138, java.util.Map r139, java.util.Map r140, boolean r141, int r142, int r143, int r144, kotlin.jvm.internal.g r145) {
        /*
            Method dump skipped, instructions count: 957
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.param.GlobalPropsParams.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.google.gson.JsonObject, com.google.gson.JsonObject, java.util.Map, java.lang.String, java.lang.String, java.lang.String, int, float, float, float, int, int, float, int, int, int, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, float, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, int, java.lang.String, java.lang.String, java.util.Map, java.util.Map, boolean, int, int, int, kotlin.jvm.internal.g):void");
    }

    public final void a(JsonObject jsonObject) {
        l.d(jsonObject, "<set-?>");
        this.settings = jsonObject;
    }

    public final void b(JsonObject jsonObject) {
        l.d(jsonObject, "<set-?>");
        this.queryItems = jsonObject;
    }

    public final void a(Map<String, ? extends Object> map) {
        Map<String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "<set-?>");
        this.injectJson = map2;
    }

    public final void q(String str) {
        l.d(str, "<set-?>");
        this.openUDid = str;
    }

    public final void r(String str) {
        l.d(str, "<set-?>");
        this.deviceId = str;
    }

    public final void c(int i) {
        this.orientation = i;
    }

    public final void a(float f) {
        this.screenWidth = f;
    }

    public final void b(float f) {
        this.screenHeight = f;
    }

    public final void d(int i) {
        this.screenWidthPx = i;
    }

    public final void e(int i) {
        this.screenHeightPx = i;
    }

    public final void c(float f) {
        this.statusBarHeight = f;
    }

    public final void f(int i) {
        this.isNotch = i;
    }

    public final void g(int i) {
        this.perf = i;
    }

    public final void h(int i) {
        this.isPad = i;
    }

    public final void s(String str) {
        l.d(str, "<set-?>");
        this.osVersion = str;
    }

    public final void t(String str) {
        l.d(str, "<set-?>");
        this.ac = str;
    }

    public final void u(String str) {
        l.d(str, "<set-?>");
        this.currentNetworkQualityInfo = str;
    }

    public final void v(String str) {
        l.d(str, "<set-?>");
        this.webcastLocale = str;
    }

    public final void w(String str) {
        l.d(str, "<set-?>");
        this.webcastGpsAccess = str;
    }

    public final void x(String str) {
        l.d(str, "<set-?>");
        this.language = str;
    }

    public final void y(String str) {
        l.d(str, "<set-?>");
        this.webcastLanguage = str;
    }

    public final void z(String str) {
        l.d(str, "<set-?>");
        this.deviceType = str;
    }

    public final void d(float f) {
        this.systemFontScale = f;
    }

    public final void A(String str) {
        l.d(str, "<set-?>");
        this.deviceBrand = str;
    }

    public final void B(String str) {
        l.d(str, "<set-?>");
        this.iid = str;
    }

    public final void C(String str) {
        l.d(str, "<set-?>");
        this.minorStatus = str;
    }

    public final void D(String str) {
        l.d(str, "<set-?>");
        this.osApi = str;
    }

    public final void E(String str) {
        l.d(str, "<set-?>");
        this.fakeRegion = str;
    }

    public final void F(String str) {
        l.d(str, "<set-?>");
        this.hostAbi = str;
    }

    public final void G(String str) {
        l.d(str, "<set-?>");
        this.cpuSupport64 = str;
    }

    public final void H(String str) {
        l.d(str, "<set-?>");
        this.resolution = str;
    }

    public final void I(String str) {
        l.d(str, "<set-?>");
        this.ts = str;
    }

    public final void J(String str) {
        l.d(str, "<set-?>");
        this.manifestVersionCode = str;
    }

    public final void K(String str) {
        l.d(str, "<set-?>");
        this.oaid = str;
    }

    public final void L(String str) {
        l.d(str, "<set-?>");
        this.cdid = str;
    }

    public final void M(String str) {
        l.d(str, "<set-?>");
        this.appType = str;
    }

    public final void N(String str) {
        l.d(str, "<set-?>");
        this.dpi = str;
    }

    public final void O(String str) {
        l.d(str, "<set-?>");
        this.effectChannel = str;
    }

    public final void P(String str) {
        l.d(str, "<set-?>");
        this.versionName = str;
    }

    public final void Q(String str) {
        l.d(str, "<set-?>");
        this.addressBookAccess = str;
    }

    public final void R(String str) {
        l.d(str, "<set-?>");
        this.rticket = str;
    }

    public final void S(String str) {
        l.d(str, "<set-?>");
        this.isAndroidPad = str;
    }

    public final void i(int i) {
        this.webcastVersion = i;
    }

    public final Map<String, Object> a() {
        return this.prefetchData;
    }

    public final Map<String, Object> b() {
        return this.storageData;
    }
}
