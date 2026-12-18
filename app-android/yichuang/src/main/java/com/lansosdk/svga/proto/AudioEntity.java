package com.lansosdk.svga.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import glide.x_.a.c;
import glide.x_.a.d;
import okio.ByteString;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class AudioEntity extends Message<AudioEntity, a> {
    public static final String DEFAULT_AUDIOKEY = "";
    private static final long serialVersionUID = 0;
    public final String audioKey;
    public final Integer endFrame;
    public final Integer startFrame;
    public final Integer startTime;
    public final Integer totalTime;
    public static final ProtoAdapter<AudioEntity> ADAPTER = new b();
    public static final Integer DEFAULT_STARTFRAME = 0;
    public static final Integer DEFAULT_ENDFRAME = 0;
    public static final Integer DEFAULT_STARTTIME = 0;
    public static final Integer DEFAULT_TOTALTIME = 0;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class a extends Message.a<AudioEntity, a> {
        public String d;
        public Integer e;

        /* renamed from: f, reason: collision with root package name */
        public Integer f4f;
        public Integer g;
        public Integer h;

        public a g(String str) {
            this.d = str;
            return this;
        }

        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public AudioEntity c() {
            return new AudioEntity(this.d, this.e, this.f4f, this.g, this.h, super.d());
        }

        public a i(Integer num) {
            this.f4f = num;
            return this;
        }

        public a j(Integer num) {
            this.e = num;
            return this;
        }

        public a k(Integer num) {
            this.g = num;
            return this;
        }

        public a l(Integer num) {
            this.h = num;
            return this;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class b extends ProtoAdapter<AudioEntity> {
        public b() {
            super(FieldEncoding.LENGTH_DELIMITED, AudioEntity.class);
        }

        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public AudioEntity c(c cVar) {
            a aVar = new a();
            long c = cVar.c();
            while (true) {
                int f2 = cVar.f();
                if (f2 == -1) {
                    cVar.d(c);
                    return aVar.c();
                }
                if (f2 == 1) {
                    aVar.g((String) ProtoAdapter.i.c(cVar));
                } else if (f2 == 2) {
                    aVar.j((Integer) ProtoAdapter.d.c(cVar));
                } else if (f2 == 3) {
                    aVar.i((Integer) ProtoAdapter.d.c(cVar));
                } else if (f2 == 4) {
                    aVar.k((Integer) ProtoAdapter.d.c(cVar));
                } else if (f2 != 5) {
                    FieldEncoding g = cVar.g();
                    aVar.a(f2, g, g.rawProtoAdapter().c(cVar));
                } else {
                    aVar.l((Integer) ProtoAdapter.d.c(cVar));
                }
            }
        }

        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public void g(d dVar, AudioEntity audioEntity) {
            String str = audioEntity.audioKey;
            if (str != null) {
                ProtoAdapter.i.k(dVar, 1, str);
            }
            Integer num = audioEntity.startFrame;
            if (num != null) {
                ProtoAdapter.d.k(dVar, 2, num);
            }
            Integer num2 = audioEntity.endFrame;
            if (num2 != null) {
                ProtoAdapter.d.k(dVar, 3, num2);
            }
            Integer num3 = audioEntity.startTime;
            if (num3 != null) {
                ProtoAdapter.d.k(dVar, 4, num3);
            }
            Integer num4 = audioEntity.totalTime;
            if (num4 != null) {
                ProtoAdapter.d.k(dVar, 5, num4);
            }
            dVar.g(audioEntity.unknownFields());
        }

        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public int l(AudioEntity audioEntity) {
            String str = audioEntity.audioKey;
            int m = str != null ? ProtoAdapter.i.m(1, str) : 0;
            Integer num = audioEntity.startFrame;
            int m2 = m + (num != null ? ProtoAdapter.d.m(2, num) : 0);
            Integer num2 = audioEntity.endFrame;
            int m3 = m2 + (num2 != null ? ProtoAdapter.d.m(3, num2) : 0);
            Integer num3 = audioEntity.startTime;
            int m4 = m3 + (num3 != null ? ProtoAdapter.d.m(4, num3) : 0);
            Integer num4 = audioEntity.totalTime;
            return m4 + (num4 != null ? ProtoAdapter.d.m(5, num4) : 0) + audioEntity.unknownFields().size();
        }
    }

    public AudioEntity(String str, Integer num, Integer num2, Integer num3, Integer num4) {
        this(str, num, num2, num3, num4, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AudioEntity)) {
            return false;
        }
        AudioEntity audioEntity = (AudioEntity) obj;
        return unknownFields().equals(audioEntity.unknownFields()) && glide.x_.a.g.a.d(this.audioKey, audioEntity.audioKey) && glide.x_.a.g.a.d(this.startFrame, audioEntity.startFrame) && glide.x_.a.g.a.d(this.endFrame, audioEntity.endFrame) && glide.x_.a.g.a.d(this.startTime, audioEntity.startTime) && glide.x_.a.g.a.d(this.totalTime, audioEntity.totalTime);
    }

    public int hashCode() {
        int i = ((Message) this).hashCode;
        if (i != 0) {
            return i;
        }
        int hashCode = unknownFields().hashCode() * 37;
        String str = this.audioKey;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 37;
        Integer num = this.startFrame;
        int hashCode3 = (hashCode2 + (num != null ? num.hashCode() : 0)) * 37;
        Integer num2 = this.endFrame;
        int hashCode4 = (hashCode3 + (num2 != null ? num2.hashCode() : 0)) * 37;
        Integer num3 = this.startTime;
        int hashCode5 = (hashCode4 + (num3 != null ? num3.hashCode() : 0)) * 37;
        Integer num4 = this.totalTime;
        int hashCode6 = hashCode5 + (num4 != null ? num4.hashCode() : 0);
        ((Message) this).hashCode = hashCode6;
        return hashCode6;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.audioKey != null) {
            sb.append(", audioKey=");
            sb.append(this.audioKey);
        }
        if (this.startFrame != null) {
            sb.append(", startFrame=");
            sb.append(this.startFrame);
        }
        if (this.endFrame != null) {
            sb.append(", endFrame=");
            sb.append(this.endFrame);
        }
        if (this.startTime != null) {
            sb.append(", startTime=");
            sb.append(this.startTime);
        }
        if (this.totalTime != null) {
            sb.append(", totalTime=");
            sb.append(this.totalTime);
        }
        StringBuilder replace = sb.replace(0, 2, "AudioEntity{");
        replace.append('}');
        return replace.toString();
    }

    public AudioEntity(String str, Integer num, Integer num2, Integer num3, Integer num4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.audioKey = str;
        this.startFrame = num;
        this.endFrame = num2;
        this.startTime = num3;
        this.totalTime = num4;
    }

    /* renamed from: newBuilder, reason: merged with bridge method [inline-methods] */
    public a m2newBuilder() {
        a aVar = new a();
        aVar.d = this.audioKey;
        aVar.e = this.startFrame;
        aVar.f4f = this.endFrame;
        aVar.g = this.startTime;
        aVar.h = this.totalTime;
        aVar.b(unknownFields());
        return aVar;
    }
}
