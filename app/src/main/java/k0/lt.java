package k0;

import android.content.IntentFilter;
import android.text.format.DateFormat;
import android.text.format.DateUtils;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class lt extends nt implements o1.r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f7733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte f7734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte f7735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f7736e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte f7737f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f7738g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte f7739h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte f7740i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public byte f7741j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public byte f7742k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public byte f7743l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte f7744m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f7745n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7746o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f7747p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ut f7750s;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int[] f7748q = {2, 3, 4, 5, 1, 6, 7, 0};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f7749r = 7;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Runnable f7751t = new a();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f7752u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f7753v = -1;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Time f7754a = new Time();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            this.f7754a = time;
            time.setToNow();
            long millis = this.f7754a.toMillis(false) / DateUtils.MINUTE_IN_MILLIS;
            boolean zIs24HourFormat = DateFormat.is24HourFormat(App.c());
            if (lt.this.f7752u == millis && lt.this.f7753v == zIs24HourFormat) {
                return;
            }
            lt.this.f7752u = millis;
            lt.this.f7753v = zIs24HourFormat ? 1 : 0;
            Time time2 = this.f7754a;
            z.k.s(227, 35, (byte) time2.hour, (byte) time2.minute, (byte) time2.second);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        st.A(this.f7751t);
        IntentFilter intentFilter = new IntentFilter();
        this.f7750s = new ut();
        App.c().registerReceiver(this.f7750s, intentFilter);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        byte b2 = bArr[i2];
        if (b2 == -86) {
            int i4 = i2 + 1;
            rt.o(bArr, i4, bArr[i4]);
        }
        switch (b2) {
            case 16:
                byte b3 = bArr[i2 + 1];
                this.f7733b = b3;
                this.f7734c = bArr[i2 + 2];
                this.f7735d = bArr[i2 + 3];
                this.f7736e = bArr[i2 + 4];
                st.z0(34, b3 & 3);
                st.z0(35, this.f7734c & 1);
                st.z0(30, this.f7735d & 3);
                st.z0(31, this.f7736e & 1);
                break;
            case 17:
                byte b4 = bArr[i2 + 1];
                this.f7733b = b4;
                byte b5 = bArr[i2 + 2];
                this.f7734c = b5;
                st.z0(32, ((b5 << 8) & 65280) | (b4 & 255));
                break;
            case 18:
                byte b6 = bArr[i2 + 1];
                this.f7733b = b6;
                st.z0(33, b6 & 7);
                break;
            case 19:
                byte b7 = bArr[i2 + 1];
                this.f7733b = b7;
                this.f7734c = bArr[i2 + 2];
                this.f7735d = bArr[i2 + 3];
                this.f7736e = bArr[i2 + 4];
                this.f7737f = bArr[i2 + 5];
                this.f7738g = bArr[i2 + 6];
                this.f7739h = bArr[i2 + 7];
                this.f7740i = bArr[i2 + 8];
                this.f7741j = bArr[i2 + 9];
                this.f7742k = bArr[i2 + 10];
                this.f7743l = bArr[i2 + 11];
                this.f7744m = bArr[i2 + 12];
                st.z0(17, b7 & 7);
                st.z0(11, this.f7734c & 1);
                st.z0(19, this.f7735d & 1);
                st.z0(20, this.f7737f & 1);
                st.z0(21, this.f7738g & 1);
                st.z0(22, this.f7739h & 1);
                st.z0(18, this.f7740i & 31);
                st.z0(12, this.f7741j & 1);
                st.z0(23, this.f7742k & 31);
                st.z0(13, this.f7743l & 1);
                st.z0(25, this.f7744m & 1);
                st.z0(24, this.f7736e & 7);
                this.f7745n = 0;
                this.f7746o = 0;
                this.f7747p = 0;
                int i5 = this.f7736e & 7;
                if (i5 == 0) {
                    this.f7746o = 1;
                } else if (i5 == 1) {
                    this.f7746o = 1;
                    this.f7747p = 1;
                } else if (i5 == 2) {
                    this.f7747p = 1;
                } else if (i5 == 3) {
                    this.f7745n = 1;
                    this.f7747p = 1;
                } else if (i5 == 4) {
                    this.f7745n = 1;
                }
                st.z0(14, this.f7745n);
                st.z0(15, this.f7746o);
                st.z0(16, this.f7747p);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        st.r0(this.f7751t);
        if (this.f7750s != null) {
            App.c().unregisterReceiver(this.f7750s);
        }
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
