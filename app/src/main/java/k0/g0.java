package k0;

import android.net.ProxyProperties;
import android.net.wifi.BatchedScanSettings;
import android.os.Process;

/* JADX INFO: loaded from: classes2.dex */
public class g0 extends nt {
    public static int F;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5505k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f5496b = new int[6];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f5497c = new int[12];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f5498d = new int[30];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f5499e = new int[30];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f5500f = new int[30];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f5501g = new int[30];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public o1.g0 f5502h = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f5503i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5504j = 10;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5506l = 255;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[][] f5507m = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, -1}, new int[]{4, 5}, new int[]{5, 18}, new int[]{6, 6}, new int[]{7, -1}, new int[]{8, 3}, new int[]{9, 4}, new int[]{10, 2}, new int[]{11, 13}, new int[]{12, -1}};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public byte f5508n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f5509o = new e();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f5510p = new f();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f5511q = new g();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Runnable f5512r = new h();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Runnable f5513s = new i();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Runnable f5514t = new j();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Runnable f5515u = new k();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Runnable f5516v = new l();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f5517w = -1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Runnable f5518x = new m();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Runnable f5519y = new a();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Runnable f5520z = new b();
    public Runnable A = new c();
    public Runnable B = new d();
    public int C = -1;
    public boolean D = false;
    public String E = ProxyProperties.LOCAL_EXCL_LIST;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            st.z0(1021, u0.b.Z);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = u0.b.D;
            if (i2 == 8 || i2 == 9 || i2 == 10) {
                String str = u0.b.l3;
                if (str != null) {
                    g0.this.p3((byte) -30, str);
                }
                String str2 = u0.b.m3;
                if (str2 != null) {
                    g0.this.p3((byte) -28, str2);
                }
                String str3 = u0.b.n3;
                if (str3 != null) {
                    g0.this.p3((byte) -29, str3);
                }
                String str4 = u0.b.o3;
                if (str4 != null) {
                    g0.this.p3((byte) -27, str4);
                }
            }
            o1.l.a().removeCallbacks(this);
            g0 g0Var = g0.this;
            int i3 = g0Var.f5504j;
            g0Var.f5504j = i3 - 1;
            if (i3 > 0) {
                o1.l.a().postDelayed(this, 10000L);
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = u0.b.D;
            int i3 = (i2 == 8 || i2 == 9 || i2 == 10) ? 1 : 0;
            int i4 = h0.c.E != 0 ? 1 : 0;
            int i5 = y0.f.f18050i;
            if (y0.f.C0 == 0) {
                i5 = 1;
            }
            z.k.s(227, 10, -26, (byte) ((i3 << 7) | (i4 << 6) | (i5 << 5) | (((u0.b.q3 != 3 || u0.b.r3 == 1) ? 0 : 1) << 4) | ((u0.b.r3 == 1 ? 1 : 0) << 3) | (((u0.b.q3 != 0 || u0.b.r3 == 1) ? 0 : 1) << 2) | 0), 0, 0, 0, y0.f.f18050i == 1 ? (byte) 0 : (byte) y0.f.C0, 0, 0, 0, 0, 0);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:10:0x0014  */
        @Override // java.lang.Runnable
        public void run() {
            boolean z2;
            int i2 = h0.c.E;
            int i3 = 4;
            boolean z3 = true;
            boolean z4 = i2 == 5 || i2 == 3 || i2 == 4;
            switch (i2) {
                case 0:
                case 1:
                case 2:
                case 6:
                    if (z4 == g0.this.D) {
                        i3 = 0;
                    }
                    break;
                case 3:
                    i3 = 2;
                    break;
                case 4:
                    i3 = 1;
                    break;
                case 5:
                    i3 = 3;
                    break;
                default:
                    i3 = 0;
                    break;
            }
            if (g0.this.C != i3) {
                g0.this.C = i3;
                z2 = true;
            } else {
                z2 = false;
            }
            if (g0.this.E.equals(h0.c.f2498h)) {
                z3 = z2;
            } else {
                g0.this.E = h0.c.f2498h;
                if (g0.this.E == null) {
                    g0.this.E = ProxyProperties.LOCAL_EXCL_LIST;
                }
            }
            if (z3) {
                if (g0.this.C != 0) {
                    g0 g0Var = g0.this;
                    g0Var.r3(g0Var.C, g0.this.E);
                }
                if (g0.this.D != z4) {
                    g0.this.D = z4;
                    g0.this.C = 0;
                }
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g0 g0Var = g0.this;
            byte b2 = (byte) (g0Var.f5508n + 1);
            g0Var.f5508n = b2;
            if (b2 > 5) {
                l0.b0.o0(g0Var.f5509o);
                g0.this.f5508n = (byte) 0;
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g0.this.a3();
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g0.this.c3();
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g0.this.p3((byte) -30, u0.b.l3);
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g0.this.p3((byte) -29, u0.b.n3);
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g0.this.p3((byte) -28, u0.b.m3);
        }
    }

    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g0.this.p3((byte) -27, u0.b.o3);
        }
    }

    public class l implements Runnable {
        public l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (pt.f9203g[0] != 0) {
                st.z0(0, 0);
                g0.this.f5504j = 10;
                o1.l.a().removeCallbacks(g0.this.f5520z);
                o1.l.a().postDelayed(g0.this.f5520z, 1000L);
            }
        }
    }

    public class m implements Runnable {
        public m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = h0.c.P / 1000;
            g0 g0Var = g0.this;
            if (g0Var.f5517w != i2) {
                g0Var.f5517w = i2;
                g0Var.u3(10, i2);
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        this.f5502h.a();
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 0;
        otVar.f8829f = 0;
        otVar.f8831h = 0;
        otVar.f8838o = 0;
        if (n0.k4.f16509c.equals("DCE")) {
            this.f8513a.f8833j = 0;
        } else {
            this.f8513a.f8833j = 1;
        }
        q3(this.f5502h.b(1, 0));
        u0.c.f17383o.a(this.f5512r, 1);
        u0.c.f17384p.a(this.f5514t, 1);
        u0.c.f17385q.a(this.f5513s, 1);
        u0.c.f17391w.a(this.f5515u, 1);
        o1.y yVar = u0.c.f17371c;
        yVar.a(this.f5516v, 1);
        h0.d.f2525c.a(this.B, 1);
        o1.y yVar2 = h0.d.f2523a;
        yVar2.a(this.B, 1);
        h0.d.f2526d.a(this.f5518x, 1);
        yVar2.a(this.A, 1);
        u0.c.f17389u.a(this.A, 1);
        u0.c.f17390v.a(this.A, 1);
        yVar.a(this.A, 1);
        o1.y yVar3 = u0.c.f17369a;
        yVar3.a(this.A, 1);
        o1.y yVar4 = y0.g.f18089d;
        yVar4.a(this.A, 1);
        yVar3.a(this.A, 1);
        if (pt.f9195c == 2) {
            u0.c.f17377i.a(this.f5519y, 1);
            yVar.a(this.f5520z, 1);
            u0.c.f17380l.a(this.f5520z, 1);
        }
        if (pt.a()) {
            if (pt.f9195c == 2) {
                u0.d.I0(0);
            }
            yVar4.a(this.f5511q, 1);
            y0.g.f18090e.a(this.f5511q, 1);
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2 + 1];
        if (b2 == -124) {
            int i4 = bArr[i2 + 2] & 255;
            int i5 = (bArr[i2 + 3] & 255) | ((bArr[i2 + 4] & 255) << 8);
            int i6 = i4 == 0 ? 10 : 1;
            st.z0(128, i4);
            st.z0(135, i5 * i6);
            st.z0(140, bArr[i2 + 5] & 255);
            st.z0(137, bArr[i2 + 6] & 255);
            return;
        }
        if (b2 == -123) {
            byte b3 = bArr[i2 + 2];
            if (b3 == 1) {
                for (int i7 = 0; i7 < 6; i7++) {
                    int i8 = i7 * 2;
                    int iC = o1.p0.c(bArr[i2 + 4 + i8], bArr[i2 + 3 + i8]);
                    int[] iArr2 = this.f5496b;
                    if (iArr2[i7] != iC) {
                        iArr2[i7] = iC;
                        o1.x.C(pt.f9201f, 129, new int[]{i7, iC}, null, null);
                    }
                }
                return;
            }
            if (b3 != 2) {
                return;
            }
            for (int i9 = 0; i9 < 12; i9++) {
                int i10 = i9 * 2;
                int iC2 = o1.p0.c(bArr[i2 + 4 + i10], bArr[i2 + 3 + i10]);
                int[] iArr3 = this.f5497c;
                if (iArr3[i9] != iC2) {
                    iArr3[i9] = iC2;
                    o1.x.C(pt.f9201f, 130, new int[]{i9, iC2 * 10}, null, null);
                }
            }
            return;
        }
        if (b2 == -24) {
            st.z0(1, (bArr[i2 + 2] & 255) - 1);
            int i11 = i2 + 3;
            st.z0(4, (bArr[i11] & 255) - 1);
            st.z0(Process.MEDIA_UID, (bArr[i11] & 255) - 1);
            st.z0(2, bArr[i2 + 4] & 255);
            return;
        }
        if (b2 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 != 17) {
            switch (b2) {
                case -121:
                    for (int i12 = 0; i12 < 30; i12++) {
                        int i13 = i12 * 2;
                        int iC3 = o1.p0.c(bArr[i2 + 3 + i13], bArr[i2 + 2 + i13]);
                        int[] iArr4 = this.f5499e;
                        if (iArr4[i12] != iC3) {
                            iArr4[i12] = iC3;
                            o1.x.C(pt.f9201f, 131, new int[]{i12, iC3 * 10}, null, null);
                        }
                    }
                    break;
                case -120:
                    st.z0(30, bArr[i2 + 2] & 255);
                    for (int i14 = 0; i14 < 12; i14++) {
                        int i15 = bArr[i2 + 3 + i14] & 255;
                        int[] iArr5 = this.f5501g;
                        if (iArr5[i14] != i15) {
                            iArr5[i14] = i15;
                            o1.x.C(pt.f9201f, 132, new int[]{i14, i15}, null, null);
                        }
                    }
                    break;
                case -119:
                    for (int i16 = 0; i16 < 30; i16++) {
                        int i17 = i16 * 2;
                        int iC4 = o1.p0.c(bArr[i2 + 3 + i17], bArr[i2 + 2 + i17]);
                        int[] iArr6 = this.f5498d;
                        if (iArr6[i16] != iC4) {
                            iArr6[i16] = iC4;
                            o1.x.C(pt.f9201f, 133, new int[]{i16, iC4}, null, null);
                        }
                    }
                    break;
                case -118:
                    st.z0(138, bArr[i2 + 2] & 255);
                    for (int i18 = 0; i18 < 30; i18++) {
                        int i19 = bArr[i2 + 3 + i18] & 255;
                        int[] iArr7 = this.f5500f;
                        if (iArr7[i18] != i19) {
                            iArr7[i18] = i19;
                            o1.x.C(pt.f9201f, 134, new int[]{i18, i19}, null, null);
                        }
                    }
                    break;
            }
            return;
        }
        st.z0(0, bArr[i2 + 3] & 255);
        int i20 = i2 + 4;
        if (bArr[i20] == 12) {
            if (o1.u.Y0().equals("com.syu.canbus")) {
                o1.u.k();
            } else {
                o1.u.v();
            }
        }
        if (pt.a()) {
            if (pt.f9195c == 2) {
                int i21 = i2 + 2;
                st.z0(1021, (bArr[i21] >> 2) & 1);
                if (((bArr[i21] >> 2) & 1) == 1) {
                    u0.d.W(1);
                } else {
                    u0.d.W(0);
                }
            }
            byte b4 = bArr[i20];
            byte b5 = bArr[i2 + 5];
            this.f5506l = b4 & 255;
            int i22 = 0;
            while (true) {
                iArr = this.f5507m;
                if (i22 >= iArr.length) {
                    break;
                }
                int i23 = this.f5506l;
                if (i23 == iArr[i22][0]) {
                    if (i23 == 0) {
                        break;
                    }
                    this.f5505k = i22;
                    break;
                }
                i22++;
            }
            int i24 = b5 & 255;
            if (i24 == 0) {
                int i25 = this.f5505k;
                if (i25 < iArr.length && i25 != 255) {
                    l0.b0.l0(iArr[i25][1], 1);
                    l0.b0.o0(this.f5509o);
                    this.f5508n = (byte) 0;
                }
                this.f5505k = 255;
                return;
            }
            if (i22 < iArr.length) {
                if (this.f5506l != 6) {
                    byte b6 = this.f5508n;
                    if (b6 == 0) {
                        this.f5508n = (byte) (b6 + 1);
                        l0.b0.l0(iArr[i22][1], 0);
                        l0.b0.a(this.f5509o);
                        return;
                    }
                    return;
                }
                if (i24 == 1) {
                    int i26 = h0.c.E;
                    if (i26 == 3 || i26 == 4 || i26 == 5) {
                        l0.b0.l0(26, 0);
                        l0.b0.l0(26, 1);
                    } else {
                        l0.b0.l0(6, 0);
                        l0.b0.l0(6, 1);
                    }
                }
                this.f5505k = 255;
            }
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f5502h.j();
        u0.c.f17383o.d(this.f5512r);
        u0.c.f17384p.d(this.f5514t);
        u0.c.f17385q.d(this.f5513s);
        u0.c.f17391w.d(this.f5515u);
        o1.y yVar = u0.c.f17371c;
        yVar.d(this.f5516v);
        h0.d.f2525c.d(this.B);
        o1.y yVar2 = h0.d.f2523a;
        yVar2.d(this.B);
        h0.d.f2526d.d(this.f5518x);
        yVar2.d(this.A);
        u0.c.f17389u.d(this.A);
        u0.c.f17390v.d(this.A);
        yVar.d(this.A);
        o1.y yVar3 = u0.c.f17369a;
        yVar3.d(this.A);
        o1.y yVar4 = y0.g.f18089d;
        yVar4.d(this.A);
        yVar3.d(this.A);
        u0.c.f17377i.d(this.f5519y);
        yVar.d(this.f5520z);
        u0.c.f17380l.d(this.f5520z);
        u0.d.I0(1);
        st.r0(this.f5510p);
        yVar4.d(this.f5511q);
        y0.g.f18090e.d(this.f5511q);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 141) {
            return;
        }
        switch (i2) {
            case 129:
                for (int i4 = 0; i4 < 6; i4++) {
                    o1.x.w(bVar, i2, new int[]{i4, this.f5496b[i4]}, null, null);
                }
                break;
            case 130:
                for (int i5 = 0; i5 < 12; i5++) {
                    o1.x.w(bVar, i2, new int[]{i5, this.f5497c[i5]}, null, null);
                }
                break;
            case 131:
                for (int i6 = 0; i6 < 30; i6++) {
                    o1.x.w(bVar, i2, new int[]{i6, this.f5499e[i6]}, null, null);
                }
                break;
            case 132:
            default:
                o1.x.v(bVar, i2, pt.f9203g[i2]);
                break;
            case 133:
                for (int i7 = 0; i7 < 30; i7++) {
                    o1.x.w(bVar, i2, new int[]{i7, this.f5498d[i7]}, null, null);
                }
                break;
        }
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 != 1005) {
            switch (i2) {
                case 0:
                    if (iArr != null && iArr.length > 0) {
                        iArr[0] = iArr[0] + 1;
                        if (iArr[0] < 1) {
                            iArr[0] = 1;
                        } else if (iArr[0] > 3) {
                            iArr[0] = 3;
                        }
                        s3(4, (byte) iArr[0]);
                        st.z0(0, iArr[0] - 1);
                        break;
                    }
                    break;
                case 1:
                    if (iArr != null && iArr.length > 0) {
                        if (iArr[0] < 1) {
                            iArr[0] = 1;
                        } else if (iArr[0] > 4) {
                            iArr[0] = 4;
                        }
                        q3(iArr[0]);
                        break;
                    }
                    break;
                case 3:
                    t3(1, iArr[0]);
                    break;
                case 4:
                    t3(2, (byte) iArr[0]);
                    break;
                case 5:
                    t3(4, (byte) iArr[0]);
                    break;
                case 6:
                    t3(5, (byte) iArr[0]);
                    break;
                case 7:
                    t3(7, (byte) iArr[0]);
                    break;
                case 8:
                    t3(8, (byte) iArr[0]);
                    break;
            }
        }
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        iArr[0] = iArr[0] + 1;
        if (iArr[0] < 1) {
            iArr[0] = 1;
        } else if (iArr[0] > 3) {
            iArr[0] = 3;
        }
        s3((byte) iArr[0], -1);
    }

    public final void a3() {
        int[] iArr = new int[15];
        int i2 = 0;
        iArr[0] = 13;
        iArr[1] = 225;
        iArr[2] = b3();
        for (int i3 = 3; i3 < 15; i3++) {
            iArr[i3] = 32;
        }
        int i4 = u0.b.D;
        if (i4 == 4) {
            int i5 = o0.e.B;
            iArr[3] = ((i5 / 100) % 10) + 48;
            iArr[4] = ((i5 % 100) / 10) + 48;
            iArr[5] = (i5 % 10) + 48;
            int i6 = o0.e.f16789r;
            iArr[7] = ((((i6 % BatchedScanSettings.MAX_INTERVAL_SEC) / 60) / 10) % 10) + 48;
            iArr[8] = (((i6 % BatchedScanSettings.MAX_INTERVAL_SEC) / 60) % 10) + 48;
            iArr[9] = (((i6 % 60) / 10) % 10) + 48;
            iArr[10] = (i6 % 10) + 48;
        } else if (i4 == 8 || i4 == 10) {
            int i7 = u0.b.u3;
            iArr[3] = ((i7 / 100) % 10) + 48;
            iArr[4] = ((i7 % 100) / 10) + 48;
            iArr[5] = (i7 % 10) + 48;
            int i8 = u0.b.w3;
            iArr[7] = ((((i8 % BatchedScanSettings.MAX_INTERVAL_SEC) / 60) / 10) % 10) + 48;
            iArr[8] = (((i8 % BatchedScanSettings.MAX_INTERVAL_SEC) / 60) % 10) + 48;
            iArr[9] = (((i8 % 60) / 10) % 10) + 48;
            iArr[10] = (i8 % 10) + 48;
        }
        int[] iArr2 = new int[16];
        iArr2[0] = 227;
        while (i2 < 15) {
            int i9 = i2 + 1;
            iArr2[i9] = iArr[i2];
            i2 = i9;
        }
        z.k.s(iArr2);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002e  */
    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    public final int b3() {
        int i2 = 13;
        switch (u0.b.D) {
            case 1:
                int i3 = w0.d.f17791h;
                if (i3 == 65536 || i3 == 65537 || i3 == 65538) {
                    i2 = 1;
                    break;
                } else if (i3 == 0 || i3 == 1) {
                    i2 = 4;
                    break;
                }
            case 0:
            case 9:
            default:
                i2 = 0;
                break;
            case 2:
            case 3:
            case 12:
                i2 = 133;
                break;
            case 4:
                if (o0.e.H == 1) {
                    i2 = 6;
                }
                break;
            case 5:
                i2 = 12;
                break;
            case 6:
                i2 = 8;
                break;
            case 7:
                i2 = 11;
                break;
            case 8:
            case 10:
                break;
            case 11:
                if (w0.d.f17791h != 1) {
                    i2 = 4;
                } else {
                    i2 = 1;
                }
                break;
            case 13:
                i2 = 21;
                break;
        }
        if (u0.b.f17342o == 1) {
            return 16;
        }
        return i2;
    }

    public final void c3() {
        int i2;
        int[] iArr = new int[12];
        int i3 = 0;
        iArr[0] = 10;
        iArr[1] = 230;
        iArr[2] = y0.f.C0;
        if (y0.f.f18050i == 1 || (i2 = y0.f.C0) == 0) {
            iArr[2] = iArr[2] | 32;
            iArr[6] = 0;
        } else {
            iArr[2] = iArr[2] & 0;
            iArr[6] = i2;
        }
        int[] iArr2 = new int[13];
        iArr2[0] = 227;
        while (i3 < 12) {
            int i4 = i3 + 1;
            iArr2[i4] = iArr[i3];
            i3 = i4;
        }
        z.k.s(iArr2);
    }

    public final void p3(byte b2, String str) {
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

    public final void q3(int i2) {
        F = i2;
        z.k.s(227, 2, -14, 5, (byte) i2);
        st.z0(3, F);
        int iB = this.f5502h.b(1, 0);
        int i3 = F;
        if (iB != i3) {
            this.f5502h.g(1, i3);
        }
    }

    public final void r3(int i2, String str) {
        if (str == null) {
            return;
        }
        int length = str.length() <= 31 ? str.length() : 31;
        byte[] bArr = new byte[32];
        char[] charArray = str.toCharArray();
        for (int i3 = 0; i3 < length; i3++) {
            bArr[i3] = (byte) charArray[i3];
        }
        for (int i4 = length; i4 < 32; i4++) {
            bArr[i4] = 32;
        }
        int[] iArr = new int[36];
        iArr[0] = -29;
        iArr[1] = 32;
        iArr[2] = -25;
        iArr[3] = (byte) i2;
        for (int i5 = 0; i5 < length; i5++) {
            iArr[4 + i5] = bArr[i5];
        }
        for (int i6 = 4 + length; i6 < 36; i6++) {
            iArr[i6] = 0;
        }
        z.k.s(iArr);
    }

    public final void s3(int i2, int i3) {
        z.k.s(227, 2, -14, (byte) i2, (byte) i3);
    }

    public final void t3(int i2, int i3) {
        z.k.s(-29, 2, -15, (byte) i2, (byte) i3);
    }

    public final void u3(int i2, int i3) {
        StringBuffer stringBuffer = new StringBuffer();
        int i4 = i3 / 60;
        int i5 = i3 % 60;
        StringBuilder sb = new StringBuilder();
        sb.append(ProxyProperties.LOCAL_EXCL_LIST);
        sb.append(i4 < 0 ? 0 : i4 / 10);
        stringBuffer.append(sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(ProxyProperties.LOCAL_EXCL_LIST);
        sb2.append(i4 < 0 ? 0 : i4 % 10);
        stringBuffer.append(sb2.toString());
        StringBuilder sb3 = new StringBuilder();
        sb3.append(ProxyProperties.LOCAL_EXCL_LIST);
        sb3.append(i5 < 0 ? 0 : i5 / 10);
        stringBuffer.append(sb3.toString());
        StringBuilder sb4 = new StringBuilder();
        sb4.append(ProxyProperties.LOCAL_EXCL_LIST);
        sb4.append(i5 < 0 ? 0 : i5 % 10);
        stringBuffer.append(sb4.toString());
        char[] charArray = stringBuffer.toString().toCharArray();
        int[] iArr = new int[17];
        iArr[0] = -29;
        iArr[1] = 13;
        iArr[2] = -31;
        iArr[3] = (byte) i2;
        iArr[4] = 32;
        iArr[5] = 32;
        iArr[6] = 32;
        iArr[7] = 32;
        int length = charArray.length;
        for (int i6 = 0; i6 < length; i6++) {
            iArr[8 + i6] = (byte) charArray[i6];
        }
        while (true) {
            int i7 = length + 8;
            if (i7 >= 17) {
                z.k.s(iArr);
                return;
            } else {
                iArr[i7] = 32;
                length++;
            }
        }
    }
}
