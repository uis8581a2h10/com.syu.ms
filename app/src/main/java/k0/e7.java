package k0;

import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class e7 extends nt {
    public static final int[] A = {0, 3, 6, 8, 10, 12, 14, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45};
    public static final int[] B = {0, 2, 3, 4, 5, 6, 7, 8, 9, 10, 12};
    public static final int[] C = {0, 2, 3, 5, 6, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 20, 22};
    public static final o1.f<d> D = new o1.f<>();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static int f4633o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static int f4634p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int f4635q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static int f4636r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f4637s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f4638t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static int f4639u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static int f4640v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static int f4641w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static int f4642x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static int f4643y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static int f4644z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4646c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f4647d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{5, 2}, new int[]{6, 13}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 18}, new int[]{10, 26}, new int[]{32, 18}, new int[]{33, 26}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4648e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f4649f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4650g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f4651h = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f4652i = {34, 204};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4653j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4654k = 100;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f4655l = new c();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4656m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4657n;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e7 e7Var = e7.this;
            e7Var.f4650g = 0;
            l0.b0.b(e7Var.f4651h);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e7 e7Var = e7.this;
            int i2 = e7Var.f4650g;
            if (i2 >= 0) {
                e7Var.f4650g = i2 + 1;
            }
            if (u0.b.f17301a0 != 1) {
                z.k.s(227, 132, 2, 9, 0);
                return;
            }
            z.k.s(227, 132, 2, 9, 1);
            int i3 = e7.this.f4650g;
            if (i3 >= 0) {
                if (i3 % 5 == 1) {
                    z.k.s(227, 132, 2, 4, 7);
                    z.k.s(227, 132, 2, 1, 11);
                }
                if (e7.this.f4650g % 5 == 2) {
                    z.k.s(227, 132, 2, 5, 7);
                    z.k.s(227, 132, 2, 2, 11);
                }
                if (e7.this.f4650g % 5 == 3) {
                    z.k.s(227, 132, 2, 6, 7);
                    z.k.s(227, 132, 2, 8, 20);
                }
                if (e7.this.f4650g % 5 == 4) {
                    z.k.s(227, 132, 2, 7, 5);
                }
                e7 e7Var2 = e7.this;
                if (e7Var2.f4650g == 20) {
                    e7Var2.f4650g = -1;
                }
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (pt.a()) {
                e7.f3(e7.this);
                if (e7.this.f4657n == 10) {
                    e7.this.f4657n = 0;
                    e7.this.K3();
                }
                if (e7.this.f4654k > 100) {
                    e7.B3(e7.this);
                    if (e7.this.f4656m == e7.this.f4654k / 100) {
                        e7.this.f4656m = 0;
                        return;
                    }
                }
                int i2 = u0.b.f17301a0;
                int i3 = u0.b.f17315f;
                int i4 = y0.f.f18050i;
                if (i2 == 0 || i3 == 0 || i4 == 1) {
                    int unused = e7.f4634p = e7.A[0];
                } else {
                    int unused2 = e7.f4634p = e7.A[o1.o0.a(y0.f.f18032c, 0, 36)];
                }
                if (e7.this.f8513a.f8825b == 1 && e7.f4633o != e7.f4634p) {
                    e7.this.Q3();
                }
                e7 e7Var = e7.this;
                if (e7Var.f8513a.f8827d == 1) {
                    e7Var.P2(null);
                    if (e7.f4635q != e7.f4638t) {
                        int unused3 = e7.f4635q = e7.f4638t;
                        e7.this.M3();
                    }
                    if (e7.f4636r != e7.f4639u) {
                        int unused4 = e7.f4636r = e7.f4639u;
                        e7.this.O3();
                    }
                    if (e7.f4637s != e7.f4640v) {
                        int unused5 = e7.f4637s = e7.f4640v;
                        e7.this.P3();
                    }
                }
                e7 e7Var2 = e7.this;
                if (e7Var2.f8513a.f8826c == 1) {
                    e7Var2.R2(null);
                    if (e7.f4641w != e7.f4643y) {
                        int unused6 = e7.f4641w = e7.f4643y;
                        e7.this.N3();
                    }
                    if (e7.f4642x != e7.f4644z) {
                        int unused7 = e7.f4642x = e7.f4644z;
                        e7.this.L3();
                    }
                }
            }
        }
    }

    public static class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4661a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4662b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f4663c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f4664d;

        public synchronized void a(int i2) {
            this.f4662b = i2;
            if (!this.f4663c) {
                this.f4663c = true;
                o1.k.a().postDelayed(this, this.f4664d);
            }
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0034  */
        @Override // java.lang.Runnable
        public synchronized void run() {
            int i2;
            z.k.s(227, 144, 2, this.f4661a, this.f4662b);
            int i3 = this.f4661a;
            if (i3 == 3 || i3 == 4 || i3 == 5) {
                int i4 = y0.f.f18027a0;
                if (i4 == 2) {
                    i2 = 3;
                } else if (i4 == 4) {
                    i2 = 0;
                } else if (i4 == 5) {
                    i2 = 2;
                } else if (i4 == 6) {
                    i2 = 4;
                } else if (i4 != 7) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                z.k.s(227, 144, 2, 7, i2);
            }
            this.f4663c = false;
        }
    }

    public static /* synthetic */ int B3(e7 e7Var) {
        int i2 = e7Var.f4656m;
        e7Var.f4656m = i2 + 1;
        return i2;
    }

    public static void J3(int i2, int i3) {
        d dVarC = D.c(i2);
        if (dVarC != null) {
            dVarC.a(i3);
        }
    }

    public static /* synthetic */ int f3(e7 e7Var) {
        int i2 = e7Var.f4657n;
        e7Var.f4657n = i2 + 1;
        return i2;
    }

    public final void K3() {
        Q3();
        N3();
        L3();
        M3();
        O3();
        P3();
    }

    public final synchronized void L3() {
        if (this.f8513a.f8826c == 0) {
            return;
        }
        J3(1, f4644z);
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    public final synchronized void M3() {
        if (this.f8513a.f8827d == 0) {
            return;
        }
        J3(3, f4638t);
    }

    public final synchronized void N3() {
        if (this.f8513a.f8826c == 0) {
            return;
        }
        J3(2, f4643y);
    }

    public final synchronized void O3() {
        if (this.f8513a.f8827d == 0) {
            return;
        }
        J3(5, f4639u);
    }

    @Override // k0.nt
    public void P2(int[] iArr) {
        if (pt.a() && this.f8513a.f8827d == 1) {
            int[] iArr2 = B;
            int[] iArr3 = y0.f.f18033c0;
            f4638t = iArr2[o1.o0.a(iArr3[0] >> 1, 0, 10)];
            f4639u = iArr2[o1.o0.a(iArr3[1] >> 1, 0, 10)];
            f4640v = iArr2[o1.o0.a(iArr3[2] >> 1, 0, 10)];
        }
    }

    public final synchronized void P3() {
        if (this.f8513a.f8827d == 0) {
            return;
        }
        J3(4, f4640v);
    }

    public final synchronized void Q3() {
        if (this.f8513a.f8825b == 0) {
            return;
        }
        int i2 = f4633o;
        int i3 = f4634p;
        if (i2 < i3) {
            f4633o = i2 + 1;
            this.f4657n = 0;
        } else if (i2 > i3) {
            f4633o = i2 - 1;
            this.f4657n = 0;
        } else {
            f4633o = i3;
        }
        J3(0, f4633o);
    }

    @Override // k0.nt
    public void R2(int[] iArr) {
        if (pt.a() && this.f8513a.f8826c == 1) {
            int[] iArr2 = C;
            f4643y = iArr2[o1.o0.a(y0.f.f18056l, 0, 16)];
            f4644z = iArr2[o1.o0.a(y0.f.f18052j, 0, 16)];
        }
    }

    @Override // k0.nt
    public void S2() {
        int i2 = (pt.f9191a >> 16) & 65535;
        ot otVar = this.f8513a;
        otVar.f8838o = 1;
        if (i2 == 2) {
            otVar.f8828e = 0;
            otVar.f8829f = 0;
            otVar.f8830g = 0;
            otVar.f8825b = 0;
            otVar.f8826c = 0;
            otVar.f8827d = 0;
            if (pt.a()) {
                u0.c.f17381m.a(this.f4649f, 1);
                return;
            }
            return;
        }
        if (i2 == 3) {
            if (App.c().getResources().getConfiguration().orientation == 1) {
                this.f8513a.f8824a = new String[]{"com.syu.canbus"};
            } else {
                this.f8513a.f8824a = null;
            }
            this.f4648e = 1;
            ot otVar2 = this.f8513a;
            otVar2.f8828e = 1;
            otVar2.f8829f = 1;
            otVar2.f8830g = 1;
            return;
        }
        if (i2 != 4) {
            otVar.f8828e = 0;
            otVar.f8829f = 0;
            otVar.f8830g = 0;
            otVar.f8825b = 0;
            otVar.f8826c = 0;
            otVar.f8827d = 0;
            return;
        }
        if (App.c().getResources().getConfiguration().orientation == 1) {
            this.f8513a.f8824a = new String[]{"com.syu.canbus"};
        } else {
            this.f8513a.f8824a = null;
        }
        this.f4648e = 2;
        ot otVar3 = this.f8513a;
        otVar3.f8828e = 1;
        otVar3.f8829f = 1;
        otVar3.f8830g = 1;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        byte b2 = bArr[i2];
        if (b2 == 3) {
            u0.d.D2(a3(bArr[i2 + 2] & 255));
            u0.d.E2(a3(bArr[i2 + 3] & 255));
            u0.d.F2(a3(bArr[i2 + 4] & 255));
            u0.d.G2(a3(bArr[i2 + 5] & 255));
            u0.d.R2(a3(bArr[i2 + 6] & 255));
            u0.d.S2(a3(bArr[i2 + 7] & 255));
            u0.d.T2(a3(bArr[i2 + 8] & 255));
            u0.d.U2(a3(bArr[i2 + 9] & 255));
            return;
        }
        int i5 = 0;
        if (b2 == 32) {
            if (pt.a()) {
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                this.f4646c = b3 & 255;
                int i6 = 0;
                while (true) {
                    iArr = this.f4647d;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    int i7 = this.f4646c;
                    if (i7 == iArr[i6][0]) {
                        if (i7 == 0) {
                            break;
                        }
                        this.f4645b = i6;
                        break;
                    }
                    i6++;
                }
                int i8 = b4 & 255;
                if (i8 == 1) {
                    if (i6 < iArr.length) {
                        l0.b0.l0(iArr[i6][1], 0);
                        return;
                    }
                    return;
                } else {
                    if (i8 == 0) {
                        int i9 = this.f4645b;
                        if (i9 < iArr.length) {
                            i4 = 255;
                            if (i9 != 255) {
                                l0.b0.l0(iArr[i9][1], 1);
                            }
                        } else {
                            i4 = 255;
                        }
                        this.f4645b = i4;
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (b2 == 36) {
            byte b5 = bArr[i2 + 2];
            st.z0(0, (b5 >> 5) & 1);
            st.z0(5, (b5 >> 4) & 1);
            st.z0(4, (b5 >> 3) & 1);
            st.z0(3, (b5 >> 2) & 1);
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b5 >> 1) & 1);
                st.z0(2, (b5 >> 0) & 1);
                return;
            } else {
                st.z0(1, (b5 >> 0) & 1);
                st.z0(2, (b5 >> 1) & 1);
                return;
            }
        }
        if (b2 == 38) {
            st.i(bArr[i2 + 2], bArr[i2 + 3], false, 1350);
            return;
        }
        if (b2 == 65) {
            st.z0(1032, ((bArr[i2 + 2] << 8) & 65280) + (bArr[i2 + 3] & 255));
            st.z0(1031, ((bArr[i2 + 4] << 8) & 65280) + (bArr[i2 + 5] & 255));
            return;
        }
        if (b2 != 85) {
            if (b2 != 87) {
                return;
            }
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        int i10 = i2 + 2;
        byte b6 = bArr[i10];
        int i11 = i2 + 3;
        byte b7 = bArr[i11];
        byte b8 = bArr[i2 + 4];
        byte b9 = bArr[i2 + 5];
        byte b10 = bArr[i2 + 6];
        byte b11 = bArr[i2 + 7];
        byte b12 = bArr[i2 + 9];
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            b6 = bArr[i11];
            b7 = bArr[i10];
        }
        int i12 = b6 & 255;
        if (i12 == 16) {
            st.z0(27, -2);
        } else if (i12 == 80) {
            st.z0(27, -3);
        } else if (i12 < 10) {
            st.z0(27, -1);
        } else {
            st.z0(27, ((i12 - 36) * 5) + 180);
        }
        int i13 = b7 & 255;
        if (i13 == 16) {
            st.z0(28, -2);
        } else if (i13 == 80) {
            st.z0(28, -3);
        } else if (i13 < 10) {
            st.z0(28, -1);
        } else {
            st.z0(28, ((i13 - 36) * 5) + 180);
        }
        st.z0(21, b8 & DhcpPacket.DHCP_DOMAIN_NAME & 255);
        st.z0(77, (b8 >> 4) & 15);
        st.z0(29, b9 & 3);
        st.z0(30, (b9 >> 4) & 3);
        st.z0(13, b10 & 1);
        st.z0(11, (b10 >> 1) & 1);
        int[] iArr2 = new int[1];
        iArr2[0] = ((b10 >> 2) & 1) == 0 ? 1 : 0;
        st.z0(14, iArr2);
        st.z0(16, (b10 >> 6) & 1);
        st.z0(12, b11 & 3);
        int i14 = b12 * 10;
        if (i14 < 400) {
            i5 = 1000 - (400 - i14);
        } else if (i14 >= 400 && i14 <= 1250) {
            i5 = (i14 + 1000) - 400;
        }
        if (i5 > 600) {
            u0.d.A3(i5);
        }
    }

    @Override // k0.nt
    public void W2() {
        l0.b0.o0(this.f4655l);
        l0.b0.p0(this.f4651h);
        u0.c.f17381m.d(this.f4649f);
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
        if (i2 != 1) {
            return;
        }
        z.k.s(227, 51, 5, iArr[0], this.f4652i[this.f4653j % 2], 37, this.f4648e, 170);
        z.k.s(227, 51, 5, iArr[0], this.f4652i[this.f4653j % 2], 37, this.f4648e, 170);
        z.k.s(227, 51, 5, iArr[0], this.f4652i[this.f4653j % 2], 37, this.f4648e, 170);
        int i3 = this.f4653j + 1;
        this.f4653j = i3;
        this.f4653j = i3 % 2;
    }

    @Override // k0.nt
    public void Z2(int i2) {
        if (pt.a() && this.f8513a.f8825b == 1) {
            f4634p = A[o1.o0.a(i2, 0, 36)];
        }
    }

    public int a3(int i2) {
        if (i2 != 0) {
            if (i2 == 1) {
                return 0;
            }
            if (i2 == 2) {
                return 3;
            }
            if (i2 == 3) {
                return 6;
            }
            if (i2 == 4) {
                return 9;
            }
        }
        return 10;
    }
}
