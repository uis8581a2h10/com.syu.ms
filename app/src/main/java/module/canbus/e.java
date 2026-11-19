package module.canbus;

import android.net.dhcp.DhcpPacket;
import android.net.wifi.BatchedScanSettings;
import android.os.SystemProperties;
import k0.nt;
import k0.ot;
import k0.pt;
import k0.st;
import o1.o0;

/* JADX INFO: loaded from: classes2.dex */
public class e extends nt {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f13970i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f13971j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f13972k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f13973l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int f13974m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static int f13975n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static int f13976o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static int f13977p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int f13978q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static int f13979r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f13980s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f13981t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int[] f13982u = {0, 2, 4, 6, 8, 10, 12, 14, 16, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int[] f13983v = {6, 8, 10, 13, 15, 16, 17, 19, 22, 24, 26};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int[] f13984w = {6, 7, 8, 9, 10, 12, 14, 15, 16, 17, 18, 20, 22, 23, 24, 25, 26};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final o1.f<RunnableC0075e> f13985x = new o1.f<>();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final o1.y f13986y = new o1.y();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13987b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Runnable f13988c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Runnable f13989d = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f13990e = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13991f = 200;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f13992g = new d();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13993h = 0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e eVar = e.this;
            int i2 = eVar.f13987b;
            if (i2 > 0) {
                eVar.f13987b = i2 - 1;
            }
            if (eVar.f13987b == 0) {
                e.a3();
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.c3();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.I3();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (pt.a()) {
                if (e.this.f13991f > 100) {
                    e.s3(e.this);
                    if (e.this.f13993h == e.this.f13991f / 100) {
                        e.this.f13993h = 0;
                        return;
                    }
                }
                int i2 = u0.b.f17301a0;
                int i3 = u0.b.f17315f;
                int i4 = y0.f.f18050i;
                if (i2 == 0 || i3 == 0 || i4 == 1) {
                    int unused = e.f13971j = e.f13982u[0];
                } else {
                    int unused2 = e.f13971j = e.f13982u[o0.a(y0.f.f18032c, 0, 36)];
                }
                if (e.this.f8513a.f8825b == 1 && e.f13970i != e.f13971j) {
                    e.this.I3();
                }
                if (e.this.f8513a.f8827d == 1) {
                    if (e.f13972k != e.f13975n) {
                        e.this.E3();
                    }
                    if (e.f13973l != e.f13976o) {
                        e.this.G3();
                    }
                    if (e.f13974m != e.f13977p) {
                        e.this.H3();
                    }
                }
                if (e.this.f8513a.f8826c == 1) {
                    if (e.f13978q != e.f13980s) {
                        e.this.F3();
                    }
                    if (e.f13979r != e.f13981t) {
                        e.this.D3();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: module.canbus.e$e, reason: collision with other inner class name */
    public static class RunnableC0075e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f13998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f13999b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f14000c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f14001d;

        public RunnableC0075e(int i2, int i3) {
            this.f13998a = i2;
            this.f14001d = i3;
        }

        public synchronized void a(int i2) {
            this.f13999b = i2;
            if (!this.f14000c) {
                this.f14000c = true;
                o1.k.a().postDelayed(this, this.f14001d);
            }
        }

        @Override // java.lang.Runnable
        public synchronized void run() {
            z.k.s(227, 2, 173, this.f13998a, this.f13999b);
            this.f14000c = false;
        }
    }

    public static void B3(int i2, int i3) {
        RunnableC0075e runnableC0075eC = f13985x.c(i2);
        if (runnableC0075eC != null) {
            runnableC0075eC.a(i3);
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
            int i5 = w0.d.f17793j;
            if (i5 % 6 != 0 || i5 == 0) {
                iArr[12] = ((i5 & 255) % 6) + 48;
            } else {
                iArr[12] = 54;
            }
            iArr[13] = 32;
            iArr[14] = 32;
            int i6 = w0.d.f17791h;
            if (i6 - 65536 == 0 || 1 == i6 - 65536 || 2 == i6 - 65536) {
                int i7 = w0.d.f17792i;
                iArr[3] = i7 / 10000 == 0 ? (i7 / 10000) + 32 : (i7 / 10000) + 48;
                iArr[4] = ((i7 % 10000) / 1000) + 48;
                iArr[5] = ((i7 % 1000) / 100) + 48;
                iArr[6] = 46;
                iArr[7] = ((i7 % 100) / 10) + 48;
                iArr[8] = ((i7 % 100) % 10) + 48;
                iArr[9] = 77;
                iArr[10] = 72;
                iArr[11] = 90;
            } else {
                int i8 = w0.d.f17792i;
                iArr[4] = (i8 % 10000) / 1000 == 0 ? ((i8 % 10000) / 1000) + 32 : ((i8 % 10000) / 1000) + 48;
                iArr[5] = ((i8 % 1000) / 100) + 48;
                iArr[6] = ((i8 % 100) / 10) + 48;
                iArr[7] = (i8 % 10) + 48;
                iArr[8] = 75;
                iArr[9] = 72;
                iArr[10] = 90;
                iArr[11] = 32;
            }
        } else if (i4 != 4) {
            if (i4 != 6) {
                if ((i4 == 8 || i4 == 9) && u0.b.v3 != 0) {
                    int i9 = u0.b.u3;
                    if (i9 <= 999) {
                        int i10 = i9 / 100;
                        iArr[9] = (i9 / 100) + 48;
                        int i11 = (i9 % 100) / 10;
                        iArr[10] = ((i9 % 100) / 10) + 48;
                        iArr[11] = (i9 % 10) + 48;
                    } else {
                        iArr[9] = 57;
                        iArr[10] = 57;
                        iArr[11] = 57;
                    }
                    int i12 = u0.b.w3;
                    iArr[3] = (i12 / BatchedScanSettings.MAX_INTERVAL_SEC) + 48;
                    iArr[4] = (((i12 % BatchedScanSettings.MAX_INTERVAL_SEC) / 60) / 10) + 48;
                    iArr[5] = (((i12 % BatchedScanSettings.MAX_INTERVAL_SEC) / 60) % 10) + 48;
                    iArr[6] = ((i12 % 60) / 10) + 48;
                    iArr[7] = (i12 % 10) + 48;
                }
            } else if (d1.d.f1605c == 1) {
                int i13 = d1.d.f1607e;
                if (i13 / 10 > 0) {
                    iArr[3] = (i13 / 10) + 48;
                }
                iArr[4] = (i13 % 10) + 48;
                iArr[5] = 45;
                int i14 = d1.d.f1606d / 100;
                int i15 = i14 / 10000;
                if (i15 > 0) {
                    iArr[6] = i15 + 48;
                }
                iArr[7] = ((i14 % 10000) / 1000) + 48;
                iArr[8] = ((i14 % 1000) / 100) + 48;
                iArr[9] = 46;
                iArr[10] = ((i14 % 100) / 10) + 48;
                iArr[11] = ((i14 % 10) / 1) + 48;
            }
        } else if (o0.e.C != 0) {
            int i16 = o0.e.B;
            iArr[3] = ((i16 / 100) % 10) + 48;
            iArr[4] = ((i16 / 10) % 10) + 48;
            iArr[5] = (i16 % 10) + 48;
            iArr[6] = 32;
            int i17 = o0.e.f16789r;
            iArr[7] = ((i17 / 60) / 10) + 48;
            iArr[8] = ((i17 / 60) % 10) + 48;
            iArr[9] = ((i17 % 60) / 10) + 48;
            iArr[10] = ((i17 % 60) % 10) + 48;
        }
        int[] iArr2 = new int[16];
        iArr2[0] = 227;
        while (i2 < 15) {
            int i18 = i2 + 1;
            iArr2[i18] = (byte) iArr[i2];
            i2 = i18;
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

    public static /* synthetic */ int s3(e eVar) {
        int i2 = eVar.f13993h;
        eVar.f13993h = i2 + 1;
        return i2;
    }

    public final void C3() {
        Z2(y0.f.f18032c);
        P2(null);
        R2(null);
    }

    public final synchronized void D3() {
        if (this.f8513a.f8826c == 0) {
            return;
        }
        B3(2, f13981t);
    }

    public final synchronized void E3() {
        if (this.f8513a.f8827d == 0) {
            return;
        }
        B3(4, f13975n);
    }

    public final synchronized void F3() {
        if (this.f8513a.f8826c == 0) {
            return;
        }
        B3(3, f13980s);
    }

    public final synchronized void G3() {
        if (this.f8513a.f8827d == 0) {
            return;
        }
        B3(5, f13976o);
    }

    public final synchronized void H3() {
        if (this.f8513a.f8827d == 0) {
            return;
        }
        B3(6, f13977p);
    }

    public final synchronized void I3() {
        if (this.f8513a.f8825b == 0) {
            return;
        }
        B3(1, f13971j);
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void P2(int[] iArr) {
        if (pt.a() && this.f8513a.f8827d == 1) {
            int[] iArr2 = f13983v;
            int[] iArr3 = y0.f.f18033c0;
            f13975n = iArr2[o0.a(iArr3[0] >> 1, 0, 10)];
            f13976o = iArr2[o0.a(iArr3[1] >> 1, 0, 10)];
            f13977p = iArr2[o0.a(iArr3[2] >> 1, 0, 10)];
        }
    }

    @Override // k0.nt
    public void R2(int[] iArr) {
        if (pt.a() && this.f8513a.f8826c == 1) {
            int[] iArr2 = f13984w;
            f13980s = iArr2[o0.a(y0.f.f18056l, 0, 16)];
            f13981t = iArr2[o0.a(y0.f.f18052j, 0, 16)];
        }
    }

    @Override // k0.nt
    public void S2() {
        if (((pt.f9191a >> 16) & 65535) != 2) {
            ot otVar = this.f8513a;
            otVar.f8824a = new String[]{"com.syu.canbus"};
            otVar.f8828e = 0;
            otVar.f8829f = 1;
            otVar.f8830g = 1;
            otVar.f8825b = 0;
            otVar.f8826c = 0;
            otVar.f8827d = 0;
        } else {
            ot otVar2 = this.f8513a;
            otVar2.f8824a = new String[]{"com.syu.canbus"};
            otVar2.f8828e = 0;
            otVar2.f8829f = 1;
            otVar2.f8830g = 1;
            otVar2.f8825b = 1;
            otVar2.f8826c = 1;
            otVar2.f8827d = 1;
            if (pt.a()) {
                init();
                l0.b0.a(this.f13992g);
                C3();
                y0.g.f18089d.a(this.f13990e, 1);
            }
        }
        if (pt.a()) {
            st.A(this.f13988c);
            w0.e.f17810a.a(this.f13988c, 1);
            w0.e.f17814e.a(this.f13988c, 1);
        }
        z.k.s(227, 2, 36, 36, 9);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005c  */
    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        byte b2 = bArr[i2 + 1];
        if (b2 == -90) {
            if (pt.a()) {
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                byte b5 = bArr[i2 + 4];
                byte b6 = bArr[i2 + 5];
                byte b7 = bArr[i2 + 6];
                byte b8 = bArr[i2 + 7];
                f13970i = o0.a(b3 & 255, 0, 45);
                f13978q = o0.a(b5 & 255, 6, 26);
                f13979r = o0.a(b4 & 255, 6, 26);
                f13972k = o0.a(b6 & 255, 6, 26);
                f13973l = o0.a(b7 & 255, 6, 26);
                f13974m = o0.a(b8 & 255, 6, 26);
                return;
            }
            return;
        }
        if (b2 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 != 49) {
            return;
        }
        byte b9 = bArr[i2 + 2];
        st.z0(10, (b9 >> 6) & 1);
        st.z0(13, (b9 >> 3) & 1);
        st.z0(14, (b9 >> 2) & 1);
        st.z0(53, b9 & 3);
        byte b10 = bArr[i2 + 6];
        if (b10 == 0) {
            i4 = 0;
            i5 = 0;
            i6 = i5;
        } else if (b10 == 12) {
            i4 = 1;
            i6 = 1;
            i5 = 0;
        } else if (b10 == 2) {
            i4 = 1;
            i5 = 0;
            i6 = i5;
        } else if (b10 == 3) {
            i6 = 1;
            i4 = 0;
            i5 = 0;
        } else if (b10 == 5) {
            i5 = 1;
            i6 = 1;
            i4 = 0;
        } else if (b10 != 6) {
            i4 = 0;
            i5 = 0;
            i6 = i5;
        } else {
            i5 = 1;
            i4 = 0;
            i6 = 0;
        }
        st.z0(18, i4);
        st.z0(19, i5);
        st.z0(20, i6);
        st.z0(21, bArr[i2 + 7] & DhcpPacket.DHCP_DOMAIN_NAME);
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            st.z0(27, bArr[i2 + 9] & 255);
            st.z0(28, bArr[i2 + 8] & 255);
        } else {
            st.z0(27, bArr[i2 + 8] & 255);
            st.z0(28, bArr[i2 + 9] & 255);
        }
        if (pt.a()) {
            int i7 = bArr[i2 + 13] & 255;
            int i8 = i7 >= 80 ? ((((i7 / 2) * 10) + ((i7 % 2) * 5)) - 400) + 1000 : 1000 - (400 - (((i7 / 2) * 10) + ((i7 % 2) * 5)));
            if (i8 > 600) {
                u0.d.A3(i8);
            }
        }
    }

    @Override // k0.nt
    public void W2() {
        st.r0(this.f13988c);
        w0.e.f17810a.d(this.f13988c);
        w0.e.f17814e.d(this.f13988c);
        l0.b0.o0(this.f13992g);
        y0.g.f18089d.d(this.f13990e);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 98) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }

    @Override // k0.nt
    public void Z2(int i2) {
        if (pt.a() && this.f8513a.f8825b == 1) {
            f13971j = f13982u[o0.a(i2, 0, 36)];
        }
    }

    public void c3() {
        int i2;
        int[] iArr = new int[15];
        this.f13987b = 4;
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

    public final void init() {
        o1.f<RunnableC0075e> fVar = f13985x;
        fVar.f(3, new RunnableC0075e(3, 100));
        fVar.f(2, new RunnableC0075e(2, 100));
        fVar.f(4, new RunnableC0075e(4, 100));
        fVar.f(6, new RunnableC0075e(6, 100));
        fVar.f(5, new RunnableC0075e(5, 100));
        fVar.f(1, new RunnableC0075e(1, 100));
    }
}
