package k0;

import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class ak extends nt {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f3360j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f3361k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static boolean f3362l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int f3363m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3365c = 255;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f3366d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 12}, new int[]{4, 13}, new int[]{5, 18}, new int[]{6, 26}, new int[]{7, -1}, new int[]{8, 3}, new int[]{9, 4}, new int[]{12, 2}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public o1.g0 f3367e = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3368f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3369g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f3370h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f3371i = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(ak.this.f3371i);
            ak.this.f3369g = 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ak akVar = ak.this;
            int i2 = akVar.f3369g - 1;
            akVar.f3369g = i2;
            if (i2 <= 0) {
                l0.b0.p0(akVar.f3371i);
                ak.this.f3369g = 5;
            }
            if (u0.b.f17301a0 == 1) {
                akVar.c3(akVar.f3367e.b(0, 0));
                switch (pt.f9191a) {
                    case 444:
                        z.k.s(227, 2, 106, 2, 50);
                        break;
                    case 65980:
                        z.k.s(227, 2, 106, 4, 50);
                        break;
                    case 131516:
                        z.k.s(227, 2, 106, 6, 50);
                        break;
                    case 2884028:
                    case 10224059:
                        z.k.s(227, 2, 36, 1, 50);
                        break;
                    case 3146174:
                        z.k.s(227, 2, 106, 7, 50);
                        break;
                    case 10289595:
                        z.k.s(227, 2, 106, 3, 50);
                        break;
                    case 10355131:
                        z.k.s(227, 2, 106, 5, 50);
                        break;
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
        this.f3367e.a();
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8838o = 1;
        otVar.f8840q = 0;
        otVar.f8832i = 0;
        u0.c.f17381m.a(this.f3370h, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2 + 1];
        if (b2 == -24) {
            int i4 = i2 + 5;
            if (f3361k != bArr[i4]) {
                f3361k = bArr[i4];
                if (pt.f9191a == 2884028) {
                    if (f3361k == 1) {
                        st.a(1);
                        return;
                    } else {
                        st.a(0);
                        return;
                    }
                }
                if (!st.l0()) {
                    if (f3361k == 1) {
                        st.a(1);
                        return;
                    } else {
                        st.a(0);
                        return;
                    }
                }
                if (f3361k != 1) {
                    if (f3362l) {
                        c.f.e().c(614);
                    }
                    f3362l = false;
                    return;
                } else {
                    if (!o1.u.S("com.syu.fourcamera2") && SystemProperties.getInt("persist.lsec.fourcamera2.show", 0) == 0 && f3360j == 0) {
                        f3362l = true;
                        c.f.e().c(590);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (b2 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 17) {
            int i5 = i2 + 2;
            f3360j = (bArr[i5] >> 2) & 1;
            this.f3365c = bArr[i2 + 4] & 255;
            int i6 = 0;
            while (true) {
                iArr = this.f3366d;
                if (i6 >= iArr.length) {
                    break;
                }
                int i7 = this.f3365c;
                if (i7 == iArr[i6][0]) {
                    if (i7 == 0) {
                        break;
                    }
                    this.f3364b = i6;
                    break;
                }
                i6++;
            }
            if (this.f3365c == 0 || (bArr[i2 + 5] & 255) == 0) {
                int i8 = this.f3364b;
                if (i8 != 255 && (bArr[i2 + 5] & 255) == 0) {
                    l0.b0.l0(iArr[i8][1], 1);
                }
                this.f3364b = 255;
            } else if (i6 < iArr.length) {
                l0.b0.l0(iArr[i6][1], 0);
            }
            byte b3 = bArr[i2 + 6];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b3 >> 7) & 1);
                st.z0(2, (b3 >> 6) & 1);
            } else {
                st.z0(1, (b3 >> 6) & 1);
                st.z0(2, (b3 >> 7) & 1);
            }
            st.z0(3, (b3 >> 4) & 1);
            st.z0(4, (b3 >> 5) & 1);
            st.z0(5, (b3 >> 3) & 1);
            st.i(bArr[i2 + 9] & 255, bArr[i2 + 8] & 255, true, 540);
            if (((bArr[i5] >> 7) & 1) == 1) {
                o1.x.C(pt.f9201f, 1049, new int[]{10, 0}, null, null);
            } else {
                o1.x.C(pt.f9201f, 1049, new int[]{10, 1}, null, null);
            }
            o1.x[] xVarArr = pt.f9201f;
            o1.x.C(xVarArr, 1049, new int[]{3, (bArr[i5] >> 3) & 1}, null, null);
            o1.x.C(xVarArr, 1049, new int[]{1, bArr[i2 + 3] & 255}, null, null);
            return;
        }
        if (b2 == 24) {
            int i9 = i2 + 3;
            int i10 = ((((bArr[i9] >> 7) & 1) << 3) & 8) | ((((bArr[i9] >> 6) & 1) << 4) & 16) | ((u0.b.f17361w << 6) & 64);
            o1.x[] xVarArr2 = pt.f9201f;
            o1.x.C(xVarArr2, 1049, new int[]{11, i10}, null, null);
            o1.x.C(xVarArr2, 1049, new int[]{12, (bArr[i2 + 2] >> 2) & 1}, null, null);
            if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                l0.c0.b((bArr[i9] >> 7) & 1, (bArr[i9] >> 6) & 1, (bArr[i9] >> 3) & 1);
                return;
            } else {
                l0.c0.a((bArr[i9] >> 7) & 1, (bArr[i9] >> 6) & 1, (bArr[i9] >> 3) & 1);
                return;
            }
        }
        if (b2 != 65) {
            return;
        }
        int i11 = i2 + 2;
        u0.d.R2(l0.c0.E0(bArr[i11] & 255));
        u0.d.S2(l0.c0.E0(bArr[i11] & 255));
        int i12 = i2 + 5;
        u0.d.T2(l0.c0.E0(bArr[i12] & 255));
        u0.d.U2(l0.c0.E0(bArr[i12] & 255));
        int i13 = i2 + 6;
        int i14 = bArr[i13] & 255;
        int i15 = bArr[i13] & 255;
        int i16 = i2 + 9;
        int i17 = bArr[i16] & 255;
        int i18 = bArr[i16] & 255;
        if (i14 == 255 && i15 == 255 && i17 == 255 && i18 == 255) {
            u0.d.C2(0);
        } else if ((l0.c0.f13057g != i14 || l0.c0.f13058h != i15 || l0.c0.f13059i != i17 || l0.c0.f13060j != i18) && u0.b.f17342o == 0) {
            u0.d.C2(1);
            l0.c0.f13061k = 4;
            l0.b0.b(l0.c0.f13062l);
        }
        l0.c0.f13057g = i14;
        l0.c0.f13058h = i15;
        l0.c0.f13059i = i17;
        l0.c0.f13060j = i18;
        u0.d.D2(l0.c0.E0(bArr[i13] & 255));
        u0.d.E2(l0.c0.E0(bArr[i13] & 255));
        u0.d.F2(l0.c0.E0(bArr[i16] & 255));
        u0.d.G2(l0.c0.E0(bArr[i16] & 255));
    }

    @Override // k0.nt
    public void W2() {
        this.f3367e.j();
        u0.c.f17381m.d(this.f3370h);
        l0.b0.p0(this.f3371i);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 8) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 != 0) {
            return;
        }
        c3(iArr[0]);
    }

    public final void c3(int i2) {
        st.z0(7, i2);
        z.k.s(227, 3, 106, 1, 1, i2);
        f3363m = i2;
        int iB = this.f3367e.b(0, 0);
        int i3 = f3363m;
        if (iB != i3) {
            this.f3367e.g(0, i3);
        }
    }
}
