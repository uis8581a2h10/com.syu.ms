package k0;

import android.text.format.DateFormat;
import android.text.format.DateUtils;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class it extends nt implements o1.r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f6666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte f6667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte f6668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f6669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte f6670f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f6671g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte f6672h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte f6673i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public byte f6674j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public byte f6675k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public byte f6676l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte f6677m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f6678n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f6679o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f6680p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int[] f6681q = {2, 3, 4, 5, 1, 6, 7, 0};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f6682r = 7;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Runnable f6683s = new a();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f6684t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f6685u = -1;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Time f6686a = new Time();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            this.f6686a = time;
            time.setToNow();
            long millis = this.f6686a.toMillis(false) / DateUtils.MINUTE_IN_MILLIS;
            boolean zIs24HourFormat = DateFormat.is24HourFormat(App.c());
            if (it.this.f6684t == millis && it.this.f6685u == zIs24HourFormat) {
                return;
            }
            it.this.f6684t = millis;
            it.this.f6685u = zIs24HourFormat ? 1 : 0;
            Time time2 = this.f6686a;
            z.k.s(227, 35, (byte) time2.hour, (byte) time2.minute, (byte) time2.second);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        switch (bArr[i2]) {
            case 16:
                byte b2 = bArr[i2 + 1];
                this.f6666b = b2;
                this.f6667c = bArr[i2 + 2];
                this.f6668d = bArr[i2 + 3];
                this.f6669e = bArr[i2 + 4];
                st.z0(34, b2 & 3);
                st.z0(35, this.f6667c & 1);
                st.z0(30, this.f6668d & 3);
                st.z0(31, this.f6669e & 1);
                break;
            case 17:
                byte b3 = bArr[i2 + 1];
                this.f6666b = b3;
                byte b4 = bArr[i2 + 2];
                this.f6667c = b4;
                st.z0(32, ((b4 << 8) & 65280) | (b3 & 255));
                break;
            case 18:
                byte b5 = bArr[i2 + 1];
                this.f6666b = b5;
                st.z0(33, b5 & 7);
                break;
            case 19:
                byte b6 = bArr[i2 + 1];
                this.f6666b = b6;
                this.f6667c = bArr[i2 + 2];
                this.f6668d = bArr[i2 + 3];
                this.f6669e = bArr[i2 + 4];
                this.f6670f = bArr[i2 + 5];
                this.f6671g = bArr[i2 + 6];
                this.f6672h = bArr[i2 + 7];
                this.f6673i = bArr[i2 + 8];
                this.f6674j = bArr[i2 + 9];
                this.f6675k = bArr[i2 + 10];
                this.f6676l = bArr[i2 + 11];
                this.f6677m = bArr[i2 + 12];
                st.z0(17, b6 & 7);
                st.z0(11, this.f6667c & 1);
                st.z0(19, this.f6668d & 1);
                st.z0(20, this.f6670f & 1);
                st.z0(21, this.f6671g & 1);
                st.z0(22, this.f6672h & 1);
                st.z0(18, this.f6673i & 31);
                st.z0(12, this.f6674j & 1);
                st.z0(23, this.f6675k & 31);
                st.z0(13, this.f6676l & 1);
                st.z0(25, this.f6677m & 1);
                st.z0(24, this.f6669e & 7);
                this.f6678n = 0;
                this.f6679o = 0;
                this.f6680p = 0;
                int i4 = this.f6669e & 7;
                if (i4 == 0) {
                    this.f6679o = 1;
                } else if (i4 == 1) {
                    this.f6679o = 1;
                    this.f6680p = 1;
                } else if (i4 == 2) {
                    this.f6680p = 1;
                } else if (i4 == 3) {
                    this.f6678n = 1;
                    this.f6680p = 1;
                } else if (i4 == 4) {
                    this.f6678n = 1;
                }
                st.z0(14, this.f6678n);
                st.z0(15, this.f6679o);
                st.z0(16, this.f6680p);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 100) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            if (e3(iArr, 1)) {
                z.k.s(227, 36, iArr[0], iArr[1]);
                return;
            }
            return;
        }
        if (i2 == 1) {
            if (e3(iArr, 1)) {
                z.k.s(227, 37, iArr[0]);
            }
        } else if (i2 == 2) {
            if (e3(iArr, 1)) {
                z.k.s(227, 38, iArr[0]);
            }
        } else if (i2 == 3) {
            if (e3(iArr, 1)) {
                z.k.s(227, 39, iArr[0], iArr[1]);
            }
        } else if (i2 == 7 && e3(iArr, 4)) {
            z.k.s(227, 35, iArr[0], iArr[1], iArr[2], iArr[3]);
        }
    }

    public final boolean e3(int[] iArr, int i2) {
        return iArr != null && iArr.length >= i2;
    }

    @Override // o1.r
    public void z1(byte[] bArr, int i2, int i3) {
        U2(bArr, i2, i3);
    }
}
