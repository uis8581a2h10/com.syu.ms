package module.canbus;

import android.drm.DrmManagerClient;
import android.net.ProxyProperties;
import android.net.dhcp.DhcpPacket;
import android.text.format.DateFormat;
import android.text.format.Time;
import android.util.Log;
import app.App;
import java.util.Calendar;
import java.util.TimeZone;
import k0.nt;
import k0.ot;
import k0.pt;
import k0.st;
import n0.k4;
import o1.o0;

/* JADX INFO: loaded from: classes2.dex */
public class u extends nt {
    public static int A;
    public static int B;
    public static int C;
    public static int D;
    public static int E;
    public static final int[] F = {0, 2, 3, 5, 6, 8, 9, 10, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40};
    public static final int[] G = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
    public static final int[] H = {0, 1, 1, 2, 2, 3, 3, 4, 5, 6, 7, 78, 8, 9, 9, 10};
    public static final o1.f<g> I = new o1.f<>();
    public static final o1.y J = new o1.y();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f14867t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static int f14868u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static int f14869v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static int f14870w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static int f14871x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static int f14872y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static int f14873z;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14876d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f14877e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14878f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14879g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14874b = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14880h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[][] f14881i = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 13}, new int[]{4, 13}, new int[]{5, 18}, new int[]{6, 26}, new int[]{7, -1}, new int[]{8, 3}, new int[]{9, 4}, new int[]{10, 2}, new int[]{11, 2}, new int[]{13, 3}, new int[]{14, 4}, new int[]{15, 16}, new int[]{16, 6}, new int[]{129, 34}, new int[]{130, 35}, new int[]{131, 32}, new int[]{132, 33}, new int[]{133, 3}, new int[]{134, 4}, new int[]{135, 32}, new int[]{136, 33}, new int[]{137, 6}, new int[]{138, 6}, new int[]{141, 1}, new int[]{139, 5}, new int[]{140, 1}, new int[]{141, 9}};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f14882j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f14883k = new b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f14884l = new c();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f14885m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f14886n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f14887o = new d();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f14888p = new e();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f14889q = 200;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Runnable f14890r = new f();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f14891s = 0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            u uVar = u.this;
            int i2 = uVar.f14874b;
            if (i2 > 0) {
                uVar.f14874b = i2 - 1;
            }
            if (uVar.f14874b == 0) {
                u.a3();
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            u.this.c3();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            long millis = time.toMillis(false) / 1000;
            boolean zIs24HourFormat = DateFormat.is24HourFormat(App.c());
            if (u.this.f14885m == millis && u.this.f14886n == zIs24HourFormat) {
                return;
            }
            u.this.f14885m = millis;
            u.this.f14886n = zIs24HourFormat ? 1 : 0;
            z.k.s(227, 10, -53, (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN), (byte) (time.month + 1), (byte) time.monthDay, (byte) time.hour, (byte) time.minute, zIs24HourFormat ? 1 : 0, (byte) (Calendar.getInstance(TimeZone.getDefault()).get(9) == 0 ? 0 : 1), 0, 0, 0);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            u.this.K3((byte) -45, u0.b.l3);
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            u.this.J3((byte) -44, u0.b.n3);
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (pt.a()) {
                if (u.this.f14889q > 100) {
                    u.C3(u.this);
                    if (u.this.f14891s == u.this.f14889q / 100) {
                        u.this.f14891s = 0;
                        return;
                    }
                }
                int i2 = u0.b.f17301a0;
                int i3 = u0.b.f17315f;
                int i4 = y0.f.f18050i;
                if (i2 == 0 || i3 == 0 || i4 == 1) {
                    int unused = u.f14868u = u.F[0];
                } else {
                    int unused2 = u.f14868u = u.F[o0.a(y0.f.f18032c, 0, 36)];
                }
                if (u.this.f8513a.f8825b == 1 && u.f14867t != u.f14868u) {
                    u.this.R3();
                }
                if (u.this.f8513a.f8827d == 1) {
                    if (u.f14869v != u.f14872y) {
                        u.this.N3();
                    }
                    if (u.f14870w != u.f14873z) {
                        u.this.P3();
                    }
                    if (u.f14871x != u.A) {
                        u.this.Q3();
                    }
                }
                if (u.this.f8513a.f8826c == 1) {
                    if (u.B != u.D) {
                        u.this.O3();
                    }
                    if (u.C != u.E) {
                        u.this.M3();
                    }
                }
            }
        }
    }

    public static class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f14899b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f14900c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f14901d;

        public g(int i2, int i3) {
            this.f14898a = i2;
            this.f14901d = i3;
        }

        public synchronized void a(int i2) {
            this.f14899b = i2;
            if (!this.f14900c) {
                this.f14900c = true;
                o1.k.a().postDelayed(this, this.f14901d);
            }
        }

        @Override // java.lang.Runnable
        public synchronized void run() {
            z.k.s(227, 2, 173, this.f14898a, this.f14899b);
            this.f14900c = false;
        }
    }

    public static /* synthetic */ int C3(u uVar) {
        int i2 = uVar.f14891s;
        uVar.f14891s = i2 + 1;
        return i2;
    }

    public static void I3(int i2, int i3) {
        g gVarC = I.c(i2);
        if (gVarC != null) {
            gVarC.a(i3);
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

    public final void J3(byte b2, String str) {
        if (str == null) {
            str = ProxyProperties.LOCAL_EXCL_LIST;
        }
        int[] iArr = new int[35];
        iArr[0] = 227;
        iArr[1] = 32;
        iArr[2] = b2;
        int length = str.length() <= 15 ? str.length() : 15;
        for (int i2 = 0; i2 < length; i2++) {
            int iCodePointAt = str.codePointAt(i2);
            int i3 = i2 << 1;
            iArr[i3 + 3] = (iCodePointAt >> 8) & 255;
            iArr[i3 + 4] = iCodePointAt & 255;
        }
        z.k.s(iArr);
    }

    public final void K3(byte b2, String str) {
        if (str == null) {
            str = ProxyProperties.LOCAL_EXCL_LIST;
        }
        int[] iArr = new int[19];
        iArr[0] = 227;
        iArr[1] = 16;
        iArr[2] = b2;
        int length = str.length() < 7 ? str.length() : 7;
        for (int i2 = 0; i2 < length; i2++) {
            int iCodePointAt = str.codePointAt(i2);
            int i3 = i2 << 1;
            iArr[i3 + 3] = (iCodePointAt >> 8) & 255;
            iArr[i3 + 4] = iCodePointAt & 255;
        }
        z.k.s(iArr);
    }

    public final void L3() {
        Z2(y0.f.f18032c);
        P2(null);
        R2(null);
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    public final synchronized void M3() {
        if (this.f8513a.f8826c == 0) {
            return;
        }
        I3(2, E);
    }

    public final synchronized void N3() {
        if (this.f8513a.f8827d == 0) {
            return;
        }
        I3(4, f14872y);
    }

    public final synchronized void O3() {
        if (this.f8513a.f8826c == 0) {
            return;
        }
        I3(3, D);
    }

    @Override // k0.nt
    public void P2(int[] iArr) {
        if (pt.a() && this.f8513a.f8827d == 1) {
            int[] iArr2 = G;
            int[] iArr3 = y0.f.f18033c0;
            f14872y = iArr2[o0.a(iArr3[0] >> 1, 0, 10)];
            f14873z = iArr2[o0.a(iArr3[1] >> 1, 0, 10)];
            A = iArr2[o0.a(iArr3[2] >> 1, 0, 10)];
        }
    }

    public final synchronized void P3() {
        if (this.f8513a.f8827d == 0) {
            return;
        }
        I3(8, f14873z);
    }

    public final synchronized void Q3() {
        if (this.f8513a.f8827d == 0) {
            return;
        }
        I3(6, A);
    }

    @Override // k0.nt
    public void R2(int[] iArr) {
        if (pt.a() && this.f8513a.f8826c == 1) {
            int[] iArr2 = H;
            D = iArr2[o0.a(y0.f.f18056l, 0, 16)];
            E = iArr2[o0.a(y0.f.f18052j, 0, 16)];
        }
    }

    public final synchronized void R3() {
        if (this.f8513a.f8825b == 0) {
            return;
        }
        I3(1, f14868u);
    }

    @Override // k0.nt
    public void S2() {
        int i2 = (pt.f9191a >> 16) & 65535;
        st.A(this.f14884l);
        u0.c.f17383o.a(this.f14887o, 1);
        u0.c.f17385q.a(this.f14888p, 1);
        this.f8513a.f8838o = 0;
        if (pt.a()) {
            st.A(this.f14882j);
            y0.g.f18089d.a(this.f14883k, 1);
            y0.g.f18090e.a(this.f14883k, 1);
            w0.e.f17810a.a(this.f14882j, 1);
            w0.e.f17814e.a(this.f14882j, 1);
        }
        if (i2 == 1 || i2 == 2) {
            if (k4.f16508b == 14) {
                ot otVar = this.f8513a;
                otVar.f8826c = 1;
                otVar.f8827d = 1;
            } else {
                ot otVar2 = this.f8513a;
                otVar2.f8826c = 0;
                otVar2.f8827d = 0;
            }
            ot otVar3 = this.f8513a;
            otVar3.f8824a = null;
            otVar3.f8828e = 0;
            otVar3.f8829f = 0;
            otVar3.f8830g = 0;
            otVar3.f8825b = 0;
            otVar3.f8832i = 0;
            return;
        }
        if (i2 == 3) {
            ot otVar4 = this.f8513a;
            otVar4.f8824a = new String[]{"com.syu.canbus"};
            otVar4.f8828e = 0;
            otVar4.f8829f = 0;
            otVar4.f8830g = 0;
            otVar4.f8825b = 0;
            otVar4.f8826c = 0;
            otVar4.f8827d = 0;
            otVar4.f8832i = 0;
            return;
        }
        if (i2 != 4) {
            ot otVar5 = this.f8513a;
            otVar5.f8824a = null;
            otVar5.f8828e = 0;
            otVar5.f8829f = 0;
            otVar5.f8830g = 0;
            otVar5.f8825b = 0;
            otVar5.f8826c = 0;
            otVar5.f8827d = 0;
            otVar5.f8832i = 0;
            return;
        }
        ot otVar6 = this.f8513a;
        otVar6.f8824a = new String[]{"com.syu.canbus"};
        otVar6.f8828e = 0;
        otVar6.f8829f = 0;
        otVar6.f8830g = 0;
        otVar6.f8825b = 1;
        otVar6.f8826c = 1;
        otVar6.f8827d = 1;
        otVar6.f8832i = 0;
        if (pt.a()) {
            init();
            l0.b0.a(this.f14890r);
            L3();
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int[][] iArr2;
        byte b2 = bArr[i2 + 1];
        if (b2 == -90) {
            byte b3 = bArr[i2 + 8];
            byte b4 = bArr[i2 + 9];
            st.z0(1, (b3 >> 4) & 1);
            st.z0(2, (b3 >> 3) & 1);
            st.z0(3, (b3 >> 0) & 7);
            st.z0(4, (b4 >> 0) & 255);
            if (pt.a()) {
                byte b5 = bArr[i2 + 2];
                byte b6 = bArr[i2 + 3];
                byte b7 = bArr[i2 + 4];
                byte b8 = bArr[i2 + 5];
                byte b9 = bArr[i2 + 7];
                f14867t = o0.a(b5 & 255, 0, 40);
                B = o0.a(b7 & 255, 0, 10);
                C = o0.a(b6 & 255, 0, 10);
                f14869v = o0.a(b8 & 255, 0, 10);
                f14870w = o0.a(b4 & 255, 0, 10);
                f14871x = o0.a(b9 & 255, 0, 10);
                return;
            }
            return;
        }
        if (b2 == -32) {
            if (pt.a()) {
                e3(bArr[i2 + 2] & 255);
                return;
            }
            return;
        }
        if (b2 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 65) {
            if (pt.a()) {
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
            return;
        }
        if (b2 == 114) {
            if (pt.a()) {
                if ((bArr[i2 + 2] & 255 & 128) == 128) {
                    this.f14875c = 1;
                } else {
                    this.f14875c = 0;
                }
                st.i(bArr[i2 + 7], bArr[i2 + 6], true, 540);
                this.f14878f = bArr[i2 + 4] & 255;
                int i4 = 0;
                while (true) {
                    iArr = this.f14881i;
                    if (i4 >= iArr.length) {
                        break;
                    }
                    int i5 = this.f14878f;
                    if (i5 == iArr[i4][0]) {
                        if (i5 == 0) {
                            break;
                        }
                        this.f14876d = i4;
                        break;
                    }
                    i4++;
                }
                if (this.f14878f != 0) {
                    if (i4 < iArr.length) {
                        l0.b0.l0(iArr[i4][1], 0);
                        return;
                    }
                    return;
                } else {
                    int i6 = this.f14876d;
                    if (i6 < iArr.length && i6 != 255) {
                        l0.b0.l0(iArr[i6][1], 1);
                    }
                    this.f14876d = 255;
                    return;
                }
            }
            return;
        }
        if (b2 == 116 && pt.a()) {
            int i7 = bArr[i2 + 2] & 255;
            this.f14880h = i7;
            if (i7 != 0) {
                this.f14880h = i7 | 128;
                int i8 = 0;
                while (true) {
                    iArr2 = this.f14881i;
                    if (i8 >= iArr2.length) {
                        break;
                    }
                    int i9 = this.f14880h;
                    if (i9 == iArr2[i8][0]) {
                        if (i9 == 0) {
                            break;
                        }
                        this.f14877e = i8;
                        break;
                    }
                    i8++;
                }
                if (this.f14880h != 0) {
                    if (i8 < iArr2.length) {
                        l0.b0.l0(iArr2[i8][1], 0);
                        return;
                    }
                    return;
                } else {
                    int i10 = this.f14877e;
                    if (i10 < iArr2.length && i10 != 255) {
                        l0.b0.l0(iArr2[i10][1], 1);
                    }
                    this.f14877e = 255;
                    return;
                }
            }
            if (i7 == 0) {
                int i11 = i2 + 3;
                int i12 = bArr[i11] & 255;
                int i13 = this.f14879g;
                if (i12 != i13) {
                    if (i13 == 0 && (bArr[i11] & 255) == 255) {
                        this.f14880h = 2;
                    } else if (!(i13 == 255 && (bArr[i11] & 255) == 0) && (bArr[i11] & 255) <= i13) {
                        this.f14880h = 2;
                    } else {
                        this.f14880h = 1;
                    }
                }
                this.f14879g = bArr[i11] & 255;
                int i14 = this.f14880h;
                if (i14 == 1) {
                    l0.b0.l0(7, 0);
                    l0.b0.l0(7, 1);
                } else if (i14 == 2) {
                    l0.b0.l0(8, 0);
                    l0.b0.l0(8, 1);
                }
            }
        }
    }

    @Override // k0.nt
    public void W2() {
        st.r0(this.f14884l);
        u0.c.f17383o.d(this.f14887o);
        u0.c.f17385q.d(this.f14888p);
        st.r0(this.f14882j);
        y0.g.f18089d.d(this.f14883k);
        y0.g.f18090e.d(this.f14883k);
        w0.e.f17810a.d(this.f14882j);
        w0.e.f17814e.d(this.f14882j);
        l0.b0.o0(this.f14890r);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 5) {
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
        } else if (T2(iArr, 2)) {
            z.k.s(227, 2, 173, iArr[0], iArr[1]);
        }
    }

    @Override // k0.nt
    public void Z2(int i2) {
        if (pt.a() && this.f8513a.f8825b == 1) {
            f14868u = F[o0.a(i2, 0, 36)];
        }
    }

    public void c3() {
        int i2;
        int[] iArr = new int[15];
        Log.d("LG", "CarDisVolume");
        this.f14874b = 4;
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
        int i3;
        switch (i2) {
            case 32:
            case 33:
            case 34:
                if (i2 != 32) {
                    if (i2 != 33) {
                        if (i2 == 34 && (i3 = w0.d.f17791h) >= 65536 && i3 < 131072) {
                            w0.f.f(65537);
                            break;
                        }
                    } else {
                        int i4 = w0.d.f17791h;
                        if (i4 >= 65536 && i4 < 131072) {
                            w0.f.f(65536);
                            break;
                        }
                    }
                } else {
                    int i5 = w0.d.f17791h;
                    if (i5 >= 0 && i5 < 65536) {
                        w0.f.f(0);
                        break;
                    }
                }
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

    public final void init() {
        o1.f<g> fVar = I;
        fVar.f(3, new g(3, 100));
        fVar.f(2, new g(2, 100));
        fVar.f(4, new g(4, 100));
        fVar.f(6, new g(6, 100));
        fVar.f(8, new g(8, 100));
        fVar.f(1, new g(1, 100));
    }
}
