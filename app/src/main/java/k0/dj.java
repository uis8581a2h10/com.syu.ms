package k0;

import android.drm.DrmManagerClient;
import android.net.ProxyProperties;
import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import android.text.format.DateFormat;
import android.text.format.DateUtils;
import android.text.format.Time;
import app.App;
import java.util.Calendar;
import java.util.TimeZone;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class dj extends nt implements o1.q {
    public static int B;
    public static int C;
    public static int D;
    public static int E;
    public static int F;
    public static int G;
    public static int H;
    public static int I;
    public static final int[] J = {0, 2, 3, 5, 6, 8, 9, 10, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40};
    public static final int[] K = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
    public static final int[] L = {0, 1, 1, 2, 2, 3, 3, 4, 5, 6, 7, 8, 8, 9, 9, 10};
    public static final o1.f<l> M = new o1.f<>();
    public static final o1.y N = new o1.y();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4373f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4374g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4375h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4369b = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4376i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[][] f4377j = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 13}, new int[]{4, 13}, new int[]{5, 18}, new int[]{6, 26}, new int[]{7, -1}, new int[]{8, 3}, new int[]{9, 4}, new int[]{10, 2}, new int[]{11, 2}, new int[]{13, 3}, new int[]{14, 4}, new int[]{15, 16}, new int[]{16, 6}, new int[]{129, 34}, new int[]{130, 35}, new int[]{131, 32}, new int[]{132, 33}, new int[]{133, 3}, new int[]{134, 4}, new int[]{135, 32}, new int[]{136, 33}, new int[]{137, 6}, new int[]{138, 9}, new int[]{141, 1}, new int[]{139, 9}, new int[]{141, 9}};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final byte[] f4378k = new byte[1024];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4379l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4380m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4381n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public byte f4382o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f4383p = new c();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f4384q = new d();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Runnable f4385r = new e();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Runnable f4386s = new f();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Runnable f4387t = new g();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Runnable f4388u = new h();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f4389v = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f4390w = -1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f4391x = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Runnable f4392y = new i();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Runnable f4393z = new a();
    public Runnable A = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17301a0 == 0 || u0.b.f17315f == 0 || dj.I == 0) {
                dj.this.Z2(0);
            } else if (u0.b.f17301a0 == 1 && u0.b.f17315f == 1 && dj.I == 1) {
                dj.this.v3();
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17301a0 == 1 && u0.b.f17315f == 1) {
                if (y0.f.f18050i == 1) {
                    dj.this.Z2(0);
                } else {
                    dj.this.Z2(y0.f.f18032c);
                }
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dj djVar = dj.this;
            byte b2 = (byte) (djVar.f4382o + 1);
            djVar.f4382o = b2;
            if (b2 > 5) {
                l0.b0.o0(djVar.f4383p);
                dj.this.f4382o = (byte) 0;
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dj djVar = dj.this;
            int i2 = djVar.f4369b;
            if (i2 > 0) {
                djVar.f4369b = i2 - 1;
            }
            if (djVar.f4369b == 0) {
                dj.a3();
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dj.this.c3();
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dj.this.x3(211, u0.b.l3);
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z.k.s(227, 2, 10, 1, 50);
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            long millis = time.toMillis(false) / DateUtils.MINUTE_IN_MILLIS;
            boolean zIs24HourFormat = DateFormat.is24HourFormat(App.c());
            if (dj.this.f4389v == millis && dj.this.f4390w == zIs24HourFormat) {
                return;
            }
            dj.this.f4389v = millis;
            dj.this.f4390w = zIs24HourFormat ? 1 : 0;
            z.k.s(227, 10, -53, (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN), (byte) (time.month + 1), (byte) time.monthDay, (byte) time.hour, (byte) time.minute, zIs24HourFormat ? 1 : 0, (byte) (Calendar.getInstance(TimeZone.getDefault()).get(9) == 0 ? 0 : 1), 0, 0, 0);
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (dj.this.f4391x) {
                dj.this.w3(dj.C);
                st.q0(dj.this.f4392y);
            }
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dj.this.w3(dj.B);
        }
    }

    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dj.this.w3(dj.B);
        }
    }

    public static class l implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4405a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4406b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f4407c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f4408d;

        public synchronized void a(int i2) {
            this.f4406b = i2;
            if (!this.f4407c) {
                this.f4407c = true;
                o1.k.a().postDelayed(this, this.f4408d);
            }
        }

        @Override // java.lang.Runnable
        public synchronized void run() {
            z.k.s(227, 2, 173, this.f4405a, this.f4406b);
            this.f4407c = false;
        }
    }

    public static void a3() {
        int[] iArr = new int[15];
        int i2 = 0;
        for (int i3 = 0; i3 < 15; i3++) {
            iArr[i3] = 32;
        }
        iArr[0] = 13;
        iArr[1] = 210;
        iArr[2] = b3();
        int i4 = u0.b.D;
        if (i4 == 1) {
            int i5 = w0.d.f17791h;
            if (i5 - 65536 == 0 || 1 == i5 - 65536 || 2 == i5 - 65536) {
                iArr[3] = 48;
                iArr[4] = ((w0.d.f17793j & 255) % 6) + 1 + 48;
                if (iArr[4] == 0) {
                    iArr[4] = 54;
                }
                int i6 = w0.d.f17792i;
                iArr[6] = i6 / 10000 == 0 ? (i6 / 10000) + 32 : (i6 / 10000) + 48;
                iArr[7] = ((i6 % 10000) / 1000) + 48;
                iArr[8] = ((i6 % 1000) / 100) + 48;
                iArr[9] = 46;
                iArr[10] = ((i6 % 100) / 10) + 48;
            } else {
                iArr[3] = 48;
                iArr[4] = ((w0.d.f17793j & 255) % 6) + 1 + 48;
                if (iArr[4] == 0) {
                    iArr[4] = 54;
                }
                int i7 = w0.d.f17792i;
                iArr[6] = i7 / 10000 == 0 ? (i7 / 10000) + 32 : (i7 / 10000) + 48;
                iArr[7] = (i7 % 10000) / 1000 == 0 ? ((i7 % 10000) / 1000) + 32 : ((i7 % 10000) / 1000) + 48;
                iArr[8] = ((i7 % 1000) / 100) + 48;
                iArr[9] = ((i7 % 100) / 10) + 48;
                iArr[10] = (i7 % 10) + 48;
            }
        } else if (i4 != 4) {
            if (i4 != 6) {
                if ((i4 == 8 || i4 == 9) && u0.b.v3 != 0) {
                    int i8 = u0.b.u3;
                    iArr[3] = ((i8 / 100) % 10) + 48;
                    iArr[4] = ((i8 / 10) % 10) + 48;
                    iArr[5] = (i8 % 10) + 48;
                    iArr[6] = 32;
                    int i9 = u0.b.w3;
                    iArr[7] = ((i9 / 60) / 10) + 48;
                    iArr[8] = ((i9 / 60) % 10) + 48;
                    iArr[9] = ((i9 % 60) / 10) + 48;
                    iArr[10] = ((i9 % 60) % 10) + 48;
                }
            } else if (d1.d.f1605c == 1) {
                int i10 = d1.d.f1607e;
                if (i10 / 10 > 0) {
                    iArr[3] = (i10 / 10) + 48;
                }
                iArr[4] = (i10 % 10) + 48;
                iArr[5] = 45;
                int i11 = d1.d.f1606d / 100;
                int i12 = i11 / 10000;
                if (i12 > 0) {
                    iArr[6] = i12 + 48;
                }
                iArr[7] = ((i11 % 10000) / 1000) + 48;
                iArr[8] = ((i11 % 1000) / 100) + 48;
                iArr[9] = 46;
                iArr[10] = ((i11 % 100) / 10) + 48;
                iArr[11] = ((i11 % 10) / 1) + 48;
            }
        } else if (o0.e.C != 0) {
            int i13 = o0.e.B;
            iArr[3] = ((i13 / 100) % 10) + 48;
            iArr[4] = ((i13 / 10) % 10) + 48;
            iArr[5] = (i13 % 10) + 48;
            iArr[6] = 32;
            int i14 = o0.e.f16789r;
            iArr[7] = ((i14 / 60) / 10) + 48;
            iArr[8] = ((i14 / 60) % 10) + 48;
            iArr[9] = ((i14 % 60) / 10) + 48;
            iArr[10] = ((i14 % 60) % 10) + 48;
        }
        int[] iArr2 = new int[16];
        iArr2[0] = 227;
        while (i2 < 15) {
            int i15 = i2 + 1;
            iArr2[i15] = (byte) iArr[i2];
            i2 = i15;
        }
        z.k.s(iArr2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:5:0x000e  */
    public static byte b3() {
        byte b2 = 3;
        switch (u0.b.D) {
            case 0:
                b2 = 9;
                break;
            case 1:
                int i2 = w0.d.f17791h;
                if (i2 - 65536 == 0) {
                    b2 = 1;
                } else if (1 == i2 - 65536) {
                    b2 = 2;
                } else if (2 != i2 - 65536) {
                    if (i2 + 0 != 0) {
                        b2 = 1 != i2 - 0 ? (byte) 0 : (byte) 5;
                    } else {
                        b2 = 4;
                    }
                }
                break;
            case 2:
            case 3:
                b2 = 10;
                break;
            case 4:
                int i3 = o0.e.H;
                if (i3 == 1) {
                    b2 = 7;
                } else if (i3 == 2) {
                    b2 = 14;
                } else if (i3 != 3) {
                    b2 = 0;
                } else {
                    b2 = 13;
                }
                break;
            case 5:
                b2 = DhcpPacket.DHCP_HOST_NAME;
                break;
            case 6:
                b2 = 8;
                break;
            case 7:
                b2 = 11;
                break;
            case 8:
            case 10:
                b2 = 13;
                break;
            case 9:
            default:
                b2 = 0;
                break;
        }
        if (u0.b.f17342o == 1) {
            return (byte) 16;
        }
        return b2;
    }

    public static int d3(int i2) {
        if (i2 == 0) {
            return 15;
        }
        if (i2 == 1) {
            return 9;
        }
        if (i2 == 2) {
            return 6;
        }
        if (i2 != 3) {
            return i2 != 4 ? 15 : 0;
        }
        return 3;
    }

    public static void u3(int i2, int i3) {
        l lVarC = M.c(i2);
        if (lVarC != null) {
            lVarC.a(i3);
        }
    }

    public static void y3(byte[] bArr) {
        if (bArr == null || bArr.length <= 2) {
            return;
        }
        int length = bArr.length - 1;
        byte b2 = bArr[0];
        for (int i2 = 1; i2 <= length; i2++) {
            b2 = (byte) (b2 + bArr[i2]);
        }
        bArr[length] = (byte) (b2 & 255);
        z.k.q(bArr);
        a.f.p().t(LogType.CANBUS, "OBD Write--> " + o1.b0.d(bArr, 0, bArr.length));
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void O2(int[] iArr) {
        if (iArr == null || iArr.length < 2) {
            return;
        }
        switch (iArr[0]) {
            case 33:
                if (iArr[1] == 0) {
                    if (pt.f9203g[10] == 1) {
                        g3(1);
                    }
                } else if (pt.f9203g[10] == 0) {
                    g3(1);
                }
                break;
            case 34:
                if (iArr[1] == 0) {
                    if (pt.f9203g[11] == 1) {
                        g3(2);
                    }
                } else if (pt.f9203g[11] == 0) {
                    g3(2);
                }
                break;
            case 35:
                if (iArr[1] == 0) {
                    if (pt.f9203g[13] == 1) {
                        g3(4);
                    }
                } else if (pt.f9203g[13] == 0) {
                    g3(4);
                }
                break;
            case 36:
                if (iArr[1] == 0) {
                    if (pt.f9203g[65] == 1) {
                        g3(5);
                    }
                } else if (pt.f9203g[65] == 0) {
                    g3(5);
                }
                break;
            case 37:
                if (iArr[1] == 0) {
                    if (pt.f9203g[16] == 1) {
                        g3(6);
                    }
                } else if (pt.f9203g[16] == 0) {
                    g3(6);
                }
                break;
            case 38:
                if (iArr[1] == 1) {
                    if (pt.f9203g[12] == 0) {
                        g3(7);
                    }
                    break;
                } else if (iArr[1] == 0 && pt.f9203g[12] == 1) {
                    g3(7);
                    break;
                }
                break;
            case 39:
                if (iArr[1] != -1) {
                    g3(12);
                } else {
                    g3(11);
                }
                break;
            case 41:
                if (iArr[1] == 0) {
                    g3(14);
                } else {
                    g3(13);
                }
                break;
            case 42:
                if (iArr[1] == 0) {
                    g3(16);
                } else {
                    g3(15);
                }
                break;
        }
    }

    @Override // k0.nt
    public void P2(int[] iArr) {
        if (this.f8513a.f8827d == 1) {
            int[] iArr2 = y0.f.f18033c0;
            D = o1.o0.a(iArr2[0] >> 1, 0, 10);
            E = o1.o0.a(iArr2[1] >> 1, 0, 10);
            int iA = o1.o0.a(iArr2[2] >> 1, 0, 10);
            F = iA;
            if (iArr == null || iArr.length == 0) {
                int[] iArr3 = K;
                u3(4, iArr3[D]);
                u3(8, iArr3[E]);
                u3(6, iArr3[F]);
                return;
            }
            if (iArr.length > 1) {
                int i2 = iArr[1];
                if (i2 == 0) {
                    u3(4, K[D]);
                } else if (i2 == 1) {
                    u3(8, K[E]);
                } else {
                    if (i2 != 2) {
                        return;
                    }
                    u3(6, K[iA]);
                }
            }
        }
    }

    @Override // k0.nt
    public void R2(int[] iArr) {
        if (this.f8513a.f8826c == 1) {
            G = o1.o0.a(y0.f.f18056l, 0, 16);
            int iA = o1.o0.a(y0.f.f18052j, 0, 16);
            H = iA;
            if (iArr == null || iArr.length == 0) {
                int[] iArr2 = L;
                u3(3, iArr2[G]);
                u3(2, iArr2[H]);
            } else if (iArr.length > 1) {
                int i2 = iArr[1];
                if (i2 == 0) {
                    u3(2, L[iA]);
                } else {
                    if (i2 != 1) {
                        return;
                    }
                    u3(3, L[G]);
                }
            }
        }
    }

    @Override // k0.nt
    public void S2() {
        this.f4389v = -1L;
        this.f4390w = -1;
        u0.c.f17383o.a(this.f4386s, 1);
        st.A(this.f4388u);
        if (App.c().getResources().getConfiguration().orientation == 1) {
            st.z(this.f4387t);
        }
        st.A(this.f4384q);
        w0.e.f17810a.a(this.f4384q, 1);
        w0.e.f17814e.a(this.f4384q, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 0;
        otVar.f8830g = 0;
        otVar.f8838o = 1;
        otVar.f8836m = new int[]{33, 34, 35, 36, 37, 38, 39, 41, 42};
        int i2 = pt.f9195c;
        if (i2 == 1 || i2 == 2) {
            otVar.f8831h = 1;
        }
        otVar.f8831h = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        byte b2;
        int[][] iArr2;
        byte b3;
        int[][] iArr3;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        byte b4 = bArr[i2 + 1];
        if (b4 == -32) {
            e3(bArr[i2 + 2] & 255);
            return;
        }
        if (b4 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b4 == 65) {
            u0.d.R2(d3(bArr[i2 + 2] & 255));
            u0.d.S2(d3(bArr[i2 + 3] & 255));
            u0.d.T2(d3(bArr[i2 + 4] & 255));
            u0.d.U2(d3(bArr[i2 + 5] & 255));
            u0.d.D2(d3(bArr[i2 + 6] & 255));
            u0.d.E2(d3(bArr[i2 + 7] & 255));
            u0.d.F2(d3(bArr[i2 + 8] & 255));
            u0.d.G2(d3(bArr[i2 + 9] & 255));
            return;
        }
        if (b4 == 114) {
            if ((bArr[i2 + 2] & 255 & 128) == 128) {
                this.f4370c = 1;
            } else {
                this.f4370c = 0;
            }
            st.p(bArr[i2 + 6] & 255, bArr[i2 + 7] & 255, 134);
            this.f4374g = bArr[i2 + 4] & 255;
            int i10 = 0;
            while (true) {
                iArr = this.f4377j;
                if (i10 >= iArr.length) {
                    break;
                }
                int i11 = this.f4374g;
                if (i11 == iArr[i10][0]) {
                    if (i11 == 0) {
                        break;
                    }
                    this.f4371d = i10;
                    break;
                }
                i10++;
            }
            if (this.f4374g != 0) {
                if (i10 >= iArr.length || (b2 = this.f4382o) != 0) {
                    return;
                }
                this.f4382o = (byte) (b2 + 1);
                if (iArr[i10][0] == 15 && pt.f9195c == 2) {
                    f3();
                } else {
                    l0.b0.l0(iArr[i10][1], 0);
                }
                l0.b0.a(this.f4383p);
                return;
            }
            int i12 = this.f4371d;
            if (i12 < iArr.length) {
                i4 = 255;
                if (i12 != 255) {
                    l0.b0.l0(iArr[i12][1], 1);
                    l0.b0.o0(this.f4383p);
                    this.f4382o = (byte) 0;
                }
            } else {
                i4 = 255;
            }
            this.f4371d = i4;
            return;
        }
        if (b4 == 116) {
            int i13 = bArr[i2 + 2] & 255;
            this.f4376i = i13;
            if (i13 != 0) {
                this.f4376i = i13 | 128;
            }
            int i14 = 0;
            while (true) {
                iArr2 = this.f4377j;
                if (i14 >= iArr2.length) {
                    break;
                }
                int i15 = this.f4376i;
                if (i15 == iArr2[i14][0]) {
                    if (i15 == 0) {
                        break;
                    }
                    this.f4372e = i14;
                    break;
                }
                i14++;
            }
            if (this.f4376i != 0) {
                if (i14 < iArr2.length) {
                    l0.b0.l0(iArr2[i14][1], 0);
                }
                b3 = 255;
            } else {
                int i16 = this.f4372e;
                if (i16 < iArr2.length) {
                    b3 = 255;
                    if (i16 != 255) {
                        l0.b0.l0(iArr2[i16][1], 1);
                    }
                } else {
                    b3 = 255;
                }
                this.f4372e = b3;
            }
            if (this.f4376i == 0) {
                int i17 = i2 + 3;
                int i18 = bArr[i17] & b3;
                int i19 = this.f4375h;
                if (i18 != i19) {
                    if (i19 == 0 && (bArr[i17] & b3) == b3) {
                        this.f4376i = 2;
                    } else if (!(i19 == b3 && (bArr[i17] & b3) == 0) && (bArr[i17] & b3) <= i19) {
                        this.f4376i = 2;
                    } else {
                        this.f4376i = 1;
                    }
                }
                this.f4375h = bArr[i17] & b3;
                int i20 = 0;
                while (true) {
                    iArr3 = this.f4377j;
                    if (i20 >= iArr3.length) {
                        break;
                    }
                    if (this.f4376i == iArr3[i20][0]) {
                        if (this.f4374g == 0) {
                            break;
                        }
                        this.f4373f = i20;
                        break;
                    }
                    i20++;
                }
                if (this.f4376i != 0) {
                    if (i20 < iArr3.length) {
                        l0.b0.l0(iArr3[i20][1], 0);
                        return;
                    }
                    return;
                }
                int i21 = this.f4373f;
                if (i21 < iArr3.length) {
                    i5 = 255;
                    if (i21 != 255) {
                        l0.b0.l0(iArr3[i21][1], 1);
                    }
                } else {
                    i5 = 255;
                }
                this.f4373f = i5;
                return;
            }
            return;
        }
        if (b4 != 49) {
            if (b4 != 50) {
                return;
            }
            int i22 = i2 + 4;
            int i23 = i2 + 5;
            st.z0(99, ((bArr[i22] << 8) & 65280) | (bArr[i23] & 255));
            st.z0(1032, ((bArr[i22] << 8) & 65280) | (bArr[i23] & 255));
            st.z0(98, (bArr[i2 + 7] & 255) | ((bArr[i2 + 6] << 8) & 65280));
            return;
        }
        byte b5 = bArr[i2 + 2];
        byte b6 = bArr[i2 + 3];
        byte b7 = bArr[i2 + 4];
        byte b8 = bArr[i2 + 6];
        byte b9 = bArr[i2 + 7];
        int i24 = i2 + 8;
        byte b10 = bArr[i24];
        int i25 = i2 + 9;
        byte b11 = bArr[i25];
        st.z0(10, (b5 >> 6) & 1);
        st.z0(62, (b5 >> 2) & 1);
        st.z0(11, (b5 >> 0) & 1);
        st.z0(12, (b6 >> 4) & 1);
        st.z0(13, (b6 >> 3) & 1);
        st.z0(16, (b7 >> 5) & 1);
        st.z0(65, (b7 >> 4) & 1);
        int i26 = b8 & 255;
        if (i26 == 1) {
            i6 = 0;
            i7 = 0;
            i8 = 0;
            i9 = 1;
        } else if (i26 == 3) {
            i6 = 0;
            i7 = 0;
            i9 = 0;
            i8 = 1;
        } else if (i26 == 12) {
            i7 = 0;
            i9 = 0;
            i6 = 1;
            i8 = 1;
        } else if (i26 == 5) {
            i6 = 0;
            i9 = 0;
            i7 = 1;
            i8 = 1;
        } else if (i26 != 6) {
            i6 = 0;
            i7 = 0;
            i8 = 0;
            i9 = 0;
        } else {
            i6 = 0;
            i8 = 0;
            i9 = 0;
            i7 = 1;
        }
        st.z0(15, 0);
        st.z0(18, i6);
        st.z0(19, i7);
        st.z0(20, i8);
        st.z0(49, i9);
        st.z0(77, b8);
        st.z0(21, b9 & 255);
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            b10 = bArr[i25];
            b11 = bArr[i24];
        }
        byte b12 = b11;
        int i27 = b10 & 255;
        if (i27 == 254) {
            st.z0(27, -2);
        } else if (i27 != 255) {
            st.z0(27, i27);
        } else {
            st.z0(27, -3);
        }
        int i28 = b12 & 255;
        if (i28 == 254) {
            st.z0(28, -2);
        } else if (i28 != 255) {
            st.z0(28, i28);
        } else {
            st.z0(28, -3);
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17383o.d(this.f4386s);
        st.r0(this.f4388u);
        if (App.c().getResources().getConfiguration().orientation == 1) {
            st.q0(this.f4387t);
        }
        st.r0(this.f4384q);
        w0.e.f17810a.d(this.f4384q);
        w0.e.f17814e.d(this.f4384q);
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
        if (i2 != 0) {
            if (i2 != 1003) {
                return;
            }
            z.k.s(227, 2, -3, 1, 0);
        } else {
            if (iArr == null || iArr.length <= 1) {
                return;
            }
            if (iArr[1] == 1) {
                y3(new byte[]{90, -91, 2, DhcpPacket.DHCP_CLIENT_IDENTIFIER, (byte) iArr[0], 1, 0});
            } else if (iArr[1] == 0) {
                y3(new byte[]{90, -91, 2, DhcpPacket.DHCP_CLIENT_IDENTIFIER, (byte) iArr[0], 0, 0});
            }
            if (iArr[1] == 1) {
                z.k.s(227, 2, 61, iArr[0], 1);
            } else if (iArr[1] == 0) {
                z.k.s(227, 2, 61, iArr[0], 0);
            }
        }
    }

    @Override // k0.nt
    public void Z2(int i2) {
        if (this.f8513a.f8825b == 1) {
            int i3 = J[o1.o0.a(i2, 0, 36)];
            C = i3;
            w3(i3);
        }
    }

    @Override // o1.q
    public void b(byte[] bArr) {
        int i2;
        int i3;
        int i4;
        if (bArr != null) {
            a.f.p().t(LogType.CANBUS, "OBD Rcv--> " + o1.b0.d(bArr, 0, bArr.length));
            int[] iArr = new int[bArr.length];
            int length = bArr.length + (-1);
            for (int i5 = 0; i5 < length; i5++) {
                iArr[i5] = bArr[i5] & 255;
            }
            o1.x.B(pt.f9201f, 1052, iArr);
        }
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        if (this.f4379l + bArr.length > 1024) {
            this.f4379l = 0;
            this.f4380m = 0;
            this.f4381n = 0;
        }
        System.arraycopy(bArr, 0, this.f4378k, this.f4379l, bArr.length);
        int length2 = this.f4379l + bArr.length;
        this.f4379l = length2;
        int i6 = this.f4381n;
        if (i6 != 0) {
            if (i6 >= length2) {
                return;
            }
            byte b2 = this.f4378k[2];
            int i7 = 3;
            while (true) {
                i4 = this.f4381n;
                if (i7 >= i4) {
                    break;
                }
                b2 = (byte) (b2 + this.f4378k[i7]);
                i7++;
            }
            byte b3 = (byte) ((b2 - 1) & 255);
            byte[] bArr2 = this.f4378k;
            if (b3 == bArr2[i4]) {
                U2(bArr2, 2, bArr2[2]);
                this.f4380m = this.f4381n + 1;
            } else {
                this.f4380m = 2;
            }
            this.f4381n = 0;
        }
        int i8 = this.f4379l - 3;
        while (true) {
            i2 = this.f4380m;
            if (i2 >= i8) {
                break;
            }
            byte[] bArr3 = this.f4378k;
            if (bArr3[i2] == 90 && bArr3[i2 + 1] == -91) {
                if (this.f4381n > 512) {
                    this.f4381n = 0;
                } else {
                    int i9 = bArr3[i2 + 2] + i2 + 4;
                    this.f4381n = i9;
                    if (i9 >= this.f4379l) {
                        this.f4381n = i9 - i2;
                        break;
                    }
                    byte b4 = bArr3[i2 + 2];
                    int i10 = i2 + 3;
                    while (true) {
                        i3 = this.f4381n;
                        if (i10 >= i3) {
                            break;
                        }
                        b4 = (byte) (b4 + this.f4378k[i10]);
                        i10++;
                    }
                    byte b5 = (byte) ((b4 - 1) & 255);
                    byte[] bArr4 = this.f4378k;
                    if (b5 == bArr4[i3]) {
                        int i11 = this.f4380m;
                        U2(bArr4, i11 + 2, bArr4[i11 + 2]);
                        this.f4380m = this.f4381n;
                    } else {
                        this.f4380m++;
                    }
                    this.f4381n = 0;
                }
            }
            this.f4380m++;
        }
        if (i2 != 0) {
            int i12 = this.f4379l - i2;
            this.f4379l = i12;
            if (i12 != 0) {
                byte[] bArr5 = this.f4378k;
                System.arraycopy(bArr5, i2, bArr5, 0, i12);
            }
            this.f4380m = 0;
        }
    }

    public void c3() {
        int i2;
        int[] iArr = new int[15];
        this.f4369b = 4;
        int i3 = 0;
        for (int i4 = 0; i4 < 15; i4++) {
            iArr[i4] = 32;
        }
        iArr[0] = 13;
        iArr[1] = 210;
        iArr[2] = b3();
        if (y0.f.f18050i == 1 || (i2 = y0.f.C0) == 0) {
            iArr[3] = 77;
            iArr[4] = 85;
            iArr[5] = 84;
            iArr[6] = 69;
        } else {
            iArr[3] = 86;
            iArr[4] = 79;
            iArr[5] = 76;
            if (i2 >= 10) {
                iArr[7] = (i2 / 10) + 48;
            }
            iArr[8] = (i2 % 10) + 48;
        }
        int[] iArr2 = new int[16];
        iArr2[0] = 227;
        while (i3 < 15) {
            int i5 = i3 + 1;
            iArr2[i5] = (byte) iArr[i3];
            i3 = i5;
        }
        z.k.s(iArr2);
    }

    public void e3(int i2) {
        switch (i2) {
            case 32:
                w0.d.f17785b.x(-2);
                break;
            case 33:
            case 34:
                w0.d.f17785b.x(-3);
                break;
            case 35:
                o1.u.E();
                break;
            case 36:
                o1.u.i();
                break;
            case 37:
                o1.u.q();
                break;
            case 38:
                o1.u.j();
                break;
            case 39:
                o1.u.i();
                break;
        }
    }

    public void f3() {
        z.k.s(227, 2, i.a.Theme_dialogTitleDecorLayout, 1, 0);
    }

    public final void g3(int i2) {
        byte b2 = (byte) i2;
        y3(new byte[]{90, -91, 2, DhcpPacket.DHCP_CLIENT_IDENTIFIER, b2, 1, 0});
        y3(new byte[]{90, -91, 2, DhcpPacket.DHCP_CLIENT_IDENTIFIER, b2, 0, 0});
        z.k.s(227, 2, 61, i2, 1);
        z.k.s(227, 2, 61, i2, 0);
    }

    public final void v3() {
        Z2(y0.f.f18032c);
        P2(null);
        R2(null);
    }

    public final synchronized void w3(int i2) {
        int i3 = B;
        int i4 = C;
        if (i3 < i4) {
            this.f4391x = false;
            int i5 = i3 + 1;
            B = i5;
            u3(1, i5);
            o1.k.a().postDelayed(new j(), 100L);
        } else if (i3 > i4) {
            this.f4391x = false;
            int i6 = i3 - 1;
            B = i6;
            u3(1, i6);
            o1.k.a().postDelayed(new k(), 100L);
        } else {
            this.f4391x = true;
            B = i4;
            u3(1, i4);
        }
    }

    public final void x3(int i2, String str) {
        if (str == null) {
            str = ProxyProperties.LOCAL_EXCL_LIST;
        }
        int[] iArr = new int[19];
        iArr[0] = 227;
        iArr[1] = 16;
        iArr[2] = i2;
        int length = str.length() <= 7 ? str.length() : 7;
        for (int i3 = 0; i3 < length; i3++) {
            int iCodePointAt = str.codePointAt(i3);
            int i4 = i3 << 1;
            iArr[i4 + 3] = (iCodePointAt >> 8) & 255;
            iArr[i4 + 4] = iCodePointAt & 255;
        }
        z.k.s(iArr);
    }
}
