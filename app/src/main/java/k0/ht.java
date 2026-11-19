package k0;

import android.content.ComponentName;
import android.content.Intent;
import android.drm.DrmManagerClient;
import android.text.format.DateFormat;
import android.text.format.DateUtils;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class ht extends nt implements o1.q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f6247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte f6248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte f6249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f6250e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte f6251f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f6252g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte f6253h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6254i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f6255j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6256k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6257l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[] f6258m = {2, 3, 4, 5, 1, 6, 7, 0};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f6259n = 7;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public o1.o f6260o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f6261p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f6262q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f6263r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f6264s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f6265t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f6266u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final byte[] f6267v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f6268w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f6269x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f6270y;

    public class a implements o1.o {
        public a() {
        }

        @Override // o1.o
        public boolean a(int i2, int[] iArr, float[] fArr, String[] strArr, Object obj) {
            if (i2 != 1) {
                return true;
            }
            u0.b.E0 = 230;
            e.e.f1659b.c();
            return true;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o1.b0.i("sBspAirKey:" + u0.b.E0);
            if (u0.b.E0 != 230) {
                return;
            }
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.syu.canbus", "com.syu.canbus.g10f.ActivityG10Light"));
            o1.u.e(intent);
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Time f6273a = new Time();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public byte f6274b = 1;

        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6273a.setToNow();
            long millis = this.f6273a.toMillis(false) / DateUtils.MINUTE_IN_MILLIS;
            boolean zIs24HourFormat = DateFormat.is24HourFormat(App.c());
            Time time = this.f6273a;
            byte b2 = (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN);
            byte b3 = (byte) (time.month + 1);
            byte b4 = (byte) time.monthDay;
            byte b5 = (byte) time.hour;
            byte b6 = (byte) time.minute;
            byte b7 = (byte) time.second;
            if (ht.this.f6263r != millis || ht.this.f6264s != zIs24HourFormat) {
                ht.this.f6263r = millis;
                ht.this.f6264s = zIs24HourFormat ? 1 : 0;
                z.k.s(227, 7, 33, b2, b3, b4, b5, b6, b7);
            }
            int i2 = this.f6273a.year;
            ht.f3(new byte[]{-1, -86, 3, 7, (byte) ((i2 >> 8) & 255), (byte) (i2 & 255), b3, b4, b5, b6, b7, 0});
        }
    }

    public ht() {
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8832i = 1;
        otVar.f8829f = 1;
        otVar.f8836m = new int[]{33, 34, 36, 38, 39, 41};
        this.f6261p = new b();
        this.f6262q = new c();
        this.f6263r = -1L;
        this.f6264s = -1;
        this.f6267v = new byte[1024];
        this.f6268w = 0;
        this.f6269x = 0;
        this.f6270y = 0;
    }

    public static void f3(byte[] bArr) {
        if (bArr == null || bArr.length <= 2) {
            return;
        }
        int length = bArr.length - 1;
        byte b2 = bArr[2];
        for (int i2 = 3; i2 <= length; i2++) {
            b2 = (byte) (b2 + bArr[i2]);
        }
        bArr[length] = (byte) (b2 & 255);
        z.k.q(bArr);
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        st.A(this.f6262q);
        z.k.s(227, 24, 0);
        this.f6260o = e.c.f1643n;
        e.c.f1643n = new a();
        e.e.f1659b.a(this.f6261p, 0);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        byte b2 = bArr[i2];
        if (b2 == 16) {
            byte b3 = bArr[i2 + 3];
            this.f6249d = b3;
            this.f6250e = bArr[i2 + 4];
            this.f6251f = bArr[i2 + 5];
            this.f6252g = bArr[i2 + 6];
            this.f6253h = bArr[i2 + 7];
            st.z0(30, b3 & 1);
            st.z0(31, (this.f6249d >> 1) & 1);
            st.z0(32, (this.f6249d >> 2) & 1);
            st.z0(33, (this.f6249d >> 4) & 1);
            st.z0(34, (this.f6249d >> 5) & 1);
            st.z0(35, (this.f6249d >> 6) & 1);
            st.z0(36, ((this.f6250e << 8) & 65280) | (this.f6251f & 255));
            st.z0(37, ((this.f6252g << 8) & 65280) | (this.f6253h & 255));
            return;
        }
        if (b2 == 17) {
            byte b4 = bArr[i2 + 1];
            this.f6247b = b4;
            this.f6248c = bArr[i2 + 2];
            this.f6249d = bArr[i2 + 3];
            this.f6250e = bArr[i2 + 4];
            this.f6251f = bArr[i2 + 5];
            st.z0(5, (b4 >> 2) & 1);
            st.z0(1, (this.f6247b >> 3) & 1);
            st.z0(2, (this.f6247b >> 4) & 1);
            st.z0(40, (this.f6247b >> 5) & 1);
            st.z0(41, this.f6248c & 1);
            st.z0(42, (this.f6248c >> 1) & 1);
            st.z0(43, (this.f6248c >> 2) & 1);
            st.z0(44, (this.f6248c >> 3) & 1);
            st.z0(45, (this.f6248c >> 4) & 1);
            st.z0(47, (this.f6248c >> 5) & 1);
            st.z0(46, ((this.f6250e << 8) & 65280) | (this.f6251f & 255));
            return;
        }
        if (b2 != 23) {
            return;
        }
        byte b5 = bArr[i2 + 1];
        this.f6247b = b5;
        this.f6248c = bArr[i2 + 2];
        this.f6249d = bArr[i2 + 3];
        st.z0(11, b5 & 1);
        st.z0(20, (this.f6247b >> 3) & 1);
        st.z0(13, (this.f6247b >> 3) & 1);
        st.z0(12, (this.f6247b >> 5) & 1);
        st.z0(22, (this.f6247b >> 6) & 1);
        int i4 = this.f6248c & 7;
        this.f6254i = i4;
        if (i4 < 0) {
            this.f6254i = 0;
        } else if (i4 > 7) {
            this.f6254i = 7;
        }
        st.z0(18, this.f6254i);
        this.f6255j = 0;
        this.f6256k = 0;
        this.f6257l = 0;
        byte b6 = this.f6248c;
        int i5 = (b6 >> 3) & 7;
        if (i5 == 0) {
            this.f6256k = 1;
        } else if (i5 == 1) {
            this.f6256k = 1;
            this.f6257l = 1;
        } else if (i5 == 2) {
            this.f6257l = 1;
        } else if (i5 == 3) {
            this.f6255j = 1;
            this.f6257l = 1;
        }
        st.z0(17, (b6 >> 3) & 7);
        st.z0(14, this.f6255j);
        st.z0(15, this.f6256k);
        st.z0(16, this.f6257l);
        st.z0(19, this.f6249d & 31);
    }

    @Override // k0.nt
    public void W2() {
        st.A(this.f6262q);
        e.c.f1643n = this.f6260o;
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
            if (e3(iArr, 2)) {
                o1.b0.i("设置命令：" + iArr[0] + " value:" + iArr[1]);
                z.k.s(227, 3, 32, iArr[0], iArr[1]);
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 4 && e3(iArr, 1)) {
                    f3(new byte[]{-1, -86, 4, 1, (byte) iArr[0], 0});
                    return;
                }
                return;
            }
            if (e3(iArr, 1)) {
                o1.b0.i("发送按键" + iArr[0]);
                f3(new byte[]{-1, -86, 2, 1, (byte) iArr[0], 0});
                return;
            }
            return;
        }
        if (e3(iArr, 3)) {
            this.f6265t = iArr[1];
            this.f6266u = iArr[2];
            o1.b0.i("发送坐标 X：" + this.f6265t + ", Y:" + this.f6266u);
            int i3 = this.f6265t;
            int i4 = this.f6266u;
            f3(new byte[]{-1, -86, 1, 4, (byte) ((i3 >> 8) & 255), (byte) (i3 & 255), (byte) ((i4 >> 8) & 255), (byte) (i4 & 255), 0});
        }
    }

    @Override // o1.q
    public void b(byte[] bArr) {
        int i2;
        int i3;
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        if (this.f6268w + bArr.length > 1024) {
            this.f6268w = 0;
            this.f6269x = 0;
            this.f6270y = 0;
        }
        System.arraycopy(bArr, 0, this.f6267v, this.f6268w, bArr.length);
        int length = this.f6268w + bArr.length;
        this.f6268w = length;
        int i4 = this.f6270y;
        if (i4 != 0) {
            if (i4 >= length) {
                return;
            }
            byte b2 = this.f6267v[2];
            int i5 = 3;
            while (true) {
                i3 = this.f6270y;
                if (i5 >= i3) {
                    break;
                }
                b2 = (byte) (b2 + this.f6267v[i5]);
                i5++;
            }
            byte b3 = (byte) ((b2 - 1) & 255);
            byte[] bArr2 = this.f6267v;
            if (b3 == bArr2[i3]) {
                U2(bArr2, 2, bArr2[2]);
                this.f6269x = this.f6270y + 1;
            } else {
                this.f6269x = 2;
            }
            this.f6270y = 0;
        }
        int i6 = this.f6268w - 3;
        while (true) {
            i2 = this.f6269x;
            if (i2 >= i6) {
                break;
            }
            byte[] bArr3 = this.f6267v;
            if (bArr3[i2] == -1 && bArr3[i2 + 1] == -86) {
                if (this.f6270y > 512) {
                    this.f6270y = 0;
                } else {
                    int i7 = i2 + 4;
                    this.f6270y = i7;
                    if (i7 >= this.f6268w) {
                        this.f6270y = i7 - i2;
                        break;
                    } else {
                        U2(bArr3, i2 + 2, 3);
                        this.f6269x = this.f6270y;
                        this.f6270y = 0;
                    }
                }
            }
            this.f6269x++;
        }
        if (i2 != 0) {
            int i8 = this.f6268w - i2;
            this.f6268w = i8;
            if (i8 != 0) {
                byte[] bArr4 = this.f6267v;
                System.arraycopy(bArr4, i2, bArr4, 0, i8);
            }
            this.f6269x = 0;
        }
    }

    public final boolean e3(int[] iArr, int i2) {
        return iArr != null && iArr.length >= i2;
    }
}
