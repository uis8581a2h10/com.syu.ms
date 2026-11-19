package k0;

import android.net.ProxyProperties;
import android.os.Process;
import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class e5 extends nt {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static int f4604v;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4607d = 255;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[][] f4608e = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, -1}, new int[]{4, 12}, new int[]{5, 18}, new int[]{6, 6}, new int[]{7, -1}, new int[]{8, 3}, new int[]{9, 4}, new int[]{10, 58}, new int[]{11, 2}, new int[]{12, -1}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4609f = 10;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4610g = 10;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public o1.g0 f4611h = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4612i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public byte f4613j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f4614k = new a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f4615l = new b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f4616m = new c();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Runnable f4617n = new d();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f4618o = new e();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f4619p = new f();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f4620q = new g();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4621r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f4622s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f4623t = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Runnable f4624u = new h();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e5 e5Var = e5.this;
            byte b2 = (byte) (e5Var.f4613j + 1);
            e5Var.f4613j = b2;
            if (b2 > 5) {
                l0.b0.o0(e5Var.f4614k);
                e5.this.f4613j = (byte) 0;
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e5.this.j3((byte) -30, u0.b.l3);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e5.this.j3((byte) -28, u0.b.m3);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e5.this.j3((byte) -29, u0.b.n3);
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e5.this.j3((byte) -27, u0.b.o3);
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = u0.b.D;
            if (i2 == 8 || i2 == 9 || i2 == 10) {
                String str = u0.b.l3;
                if (str != null) {
                    e5.this.j3((byte) -30, str);
                }
                String str2 = u0.b.m3;
                if (str2 != null) {
                    e5.this.j3((byte) -28, str2);
                }
                String str3 = u0.b.n3;
                if (str3 != null) {
                    e5.this.j3((byte) -29, str3);
                }
                String str4 = u0.b.o3;
                if (str4 != null) {
                    e5.this.j3((byte) -27, str4);
                }
            }
            o1.l.a().removeCallbacks(this);
            e5 e5Var = e5.this;
            int i3 = e5Var.f4610g;
            e5Var.f4610g = i3 - 1;
            if (i3 > 0) {
                o1.l.a().postDelayed(this, 10000L);
            }
        }
    }

    public class g implements Runnable {
        public g() {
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

    public class h implements Runnable {
        public h() {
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
                    if (z4 == e5.this.f4622s) {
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
            if (e5.this.f4621r != i3) {
                e5.this.f4621r = i3;
                z2 = true;
            } else {
                z2 = false;
            }
            if (e5.this.f4623t.equals(h0.c.f2498h)) {
                z3 = z2;
            } else {
                e5.this.f4623t = h0.c.f2498h;
                if (e5.this.f4623t == null) {
                    e5.this.f4623t = ProxyProperties.LOCAL_EXCL_LIST;
                }
            }
            if (z3) {
                if (e5.this.f4621r != 0) {
                    e5 e5Var = e5.this;
                    e5Var.l3(e5Var.f4621r, e5.this.f4623t);
                }
                if (e5.this.f4622s != z4) {
                    e5.this.f4622s = z4;
                    e5.this.f4621r = 0;
                }
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        this.f4611h.a();
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8838o = 0;
        z.k.s(227, 2, 45, 2, 7);
        k3(this.f4611h.b(1, 0));
        u0.c.f17383o.a(this.f4615l, 1);
        u0.c.f17384p.a(this.f4616m, 1);
        u0.c.f17385q.a(this.f4617n, 1);
        h0.d.f2525c.a(this.f4624u, 1);
        o1.y yVar = h0.d.f2523a;
        yVar.a(this.f4624u, 1);
        yVar.a(this.f4620q, 1);
        u0.c.f17391w.a(this.f4618o, 1);
        u0.c.f17389u.a(this.f4620q, 1);
        u0.c.f17390v.a(this.f4620q, 1);
        u0.c.f17369a.a(this.f4620q, 1);
        y0.g.f18089d.a(this.f4620q, 1);
        u0.c.f17371c.a(this.f4620q, 1);
        y0.g.f18090e.a(this.f4620q, 1);
        if (pt.a()) {
            st.A(l0.h0.f13104f);
            w0.e.f17810a.a(l0.h0.f13104f, 1);
            w0.e.f17814e.a(l0.h0.f13104f, 1);
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2;
        byte b3 = bArr[i2 + 1];
        if (b3 == -24) {
            st.z0(Process.MEDIA_UID, (bArr[i2 + 3] & 255) - 1);
            return;
        }
        if (b3 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b3 == 65) {
            if (pt.a()) {
                u0.d.R2(l0.h0.p(bArr[i2 + 2] & 255));
                u0.d.S2(l0.h0.p(bArr[i2 + 3] & 255));
                u0.d.T2(l0.h0.p(bArr[i2 + 4] & 255));
                u0.d.U2(l0.h0.p(bArr[i2 + 5] & 255));
                int i4 = i2 + 6;
                u0.d.D2(l0.h0.p(bArr[i4] & 255));
                u0.d.E2(l0.h0.p(bArr[i4] & 255));
                int i5 = i2 + 9;
                u0.d.F2(l0.h0.p(bArr[i5] & 255));
                u0.d.G2(l0.h0.p(bArr[i5] & 255));
                return;
            }
            return;
        }
        if (b3 != 17) {
            if (b3 != 18) {
                return;
            }
            byte b4 = bArr[i2 + 4];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b4 >> 6) & 1);
                st.z0(2, (b4 >> 7) & 1);
            } else {
                st.z0(1, (b4 >> 7) & 1);
                st.z0(2, (b4 >> 6) & 1);
            }
            st.z0(3, (b4 >> 5) & 1);
            st.z0(4, (b4 >> 4) & 1);
            st.z0(5, (b4 >> 3) & 1);
            st.z0(0, (b4 >> 2) & 1);
            return;
        }
        if (pt.a()) {
            byte b5 = bArr[i2 + 4];
            byte b6 = bArr[i2 + 5];
            this.f4606c = b5 & 255;
            int i6 = 0;
            while (true) {
                iArr = this.f4608e;
                if (i6 >= iArr.length) {
                    break;
                }
                int i7 = this.f4606c;
                if (i7 == iArr[i6][0]) {
                    if (i7 == 0) {
                        break;
                    }
                    this.f4605b = i6;
                    break;
                }
                i6++;
            }
            int i8 = b6 & 255;
            if (i8 == 1) {
                if (i6 < iArr.length && (b2 = this.f4613j) == 0) {
                    this.f4613j = (byte) (b2 + 1);
                    l0.b0.l0(iArr[i6][1], 0);
                    l0.b0.a(this.f4614k);
                }
            } else if (i8 == 0) {
                int i9 = this.f4605b;
                if (i9 < iArr.length && i9 != 255) {
                    l0.b0.l0(iArr[i9][1], 1);
                    l0.b0.o0(this.f4614k);
                    this.f4613j = (byte) 0;
                }
                this.f4605b = 255;
            }
            st.l(bArr[i2 + 9], bArr[i2 + 8], true, 5000);
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f4611h.j();
        u0.c.f17383o.d(this.f4615l);
        u0.c.f17384p.d(this.f4616m);
        u0.c.f17385q.d(this.f4617n);
        h0.d.f2525c.d(this.f4624u);
        o1.y yVar = h0.d.f2523a;
        yVar.d(this.f4624u);
        yVar.d(this.f4620q);
        u0.c.f17391w.d(this.f4618o);
        u0.c.f17389u.d(this.f4620q);
        u0.c.f17390v.d(this.f4620q);
        u0.c.f17369a.d(this.f4620q);
        y0.g.f18089d.d(this.f4620q);
        u0.c.f17371c.d(this.f4620q);
        y0.g.f18090e.d(this.f4620q);
        st.r0(l0.h0.f13104f);
        w0.e.f17810a.d(l0.h0.f13104f);
        w0.e.f17814e.d(l0.h0.f13104f);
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
        if (i2 == 1005 && iArr != null && iArr.length > 0) {
            iArr[0] = iArr[0] + 1;
            if (iArr[0] < 1) {
                iArr[0] = 1;
            } else if (iArr[0] > 3) {
                iArr[0] = 3;
            }
            k3(iArr[0]);
        }
    }

    public final void j3(byte b2, String str) {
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

    public final void k3(int i2) {
        f4604v = i2;
        z.k.s(227, 2, -14, (byte) i2, -1);
        int iB = this.f4611h.b(1, 0);
        int i3 = f4604v;
        if (iB != i3) {
            this.f4611h.g(1, i3);
        }
    }

    public final void l3(int i2, String str) {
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
        int[] iArr = new int[35];
        iArr[0] = -29;
        iArr[1] = 32;
        iArr[2] = -25;
        iArr[3] = (byte) i2;
        for (int i5 = 0; i5 < length; i5++) {
            iArr[4 + i5] = bArr[i5];
        }
        for (int i6 = 4 + length; i6 < 35; i6++) {
            iArr[i6] = 0;
        }
        z.k.s(iArr);
    }
}
