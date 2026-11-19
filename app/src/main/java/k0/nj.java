package k0;

import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class nj extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8367c = 255;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f8368d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 12}, new int[]{4, 13}, new int[]{5, 18}, new int[]{6, 26}, new int[]{7, -1}, new int[]{8, 3}, new int[]{9, 4}, new int[]{12, 2}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8369e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f8370f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f8371g = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(nj.this.f8371g);
            nj.this.f8369e = 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            nj njVar = nj.this;
            int i2 = njVar.f8369e - 1;
            njVar.f8369e = i2;
            if (i2 > 0) {
                int i3 = u0.b.f17301a0;
            } else {
                l0.b0.p0(njVar.f8371g);
                nj.this.f8369e = 5;
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        otVar.f8838o = 1;
        otVar.f8840q = 1;
        otVar.f8832i = 0;
        u0.c.f17381m.a(this.f8370f, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2 + 1];
        if (b2 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 17) {
            this.f8367c = bArr[i2 + 4] & 255;
            int i4 = bArr[i2 + 5] & 255;
            int i5 = 0;
            while (true) {
                iArr = this.f8368d;
                if (i5 >= iArr.length) {
                    break;
                }
                int i6 = this.f8367c;
                if (i6 == iArr[i5][0]) {
                    if (i6 == 0) {
                        break;
                    }
                    this.f8366b = i5;
                    break;
                }
                i5++;
            }
            int i7 = i4 & 255;
            if (i7 == 1) {
                if (i5 < iArr.length) {
                    l0.b0.l0(iArr[i5][1], 0);
                }
            } else if (i7 == 0) {
                int i8 = this.f8366b;
                if (i8 < iArr.length && i8 != 255) {
                    l0.b0.l0(iArr[i8][1], 1);
                }
                this.f8366b = 255;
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
            st.z0(0, (b3 >> 2) & 1);
            st.i(bArr[i2 + 9] & 255, bArr[i2 + 8] & 255, true, 540);
            return;
        }
        if (b2 == 24) {
            if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                int i9 = i2 + 3;
                l0.c0.b((bArr[i9] >> 7) & 1, (bArr[i9] >> 6) & 1, (bArr[i9] >> 3) & 1);
                return;
            } else {
                int i10 = i2 + 3;
                l0.c0.a((bArr[i10] >> 7) & 1, (bArr[i10] >> 6) & 1, (bArr[i10] >> 3) & 1);
                return;
            }
        }
        if (b2 != 65) {
            return;
        }
        u0.d.R2(l0.c0.b1(bArr[i2 + 2] & 255));
        u0.d.S2(l0.c0.E0(bArr[i2 + 3] & 255));
        u0.d.T2(l0.c0.E0(bArr[i2 + 4] & 255));
        u0.d.U2(l0.c0.b1(bArr[i2 + 5] & 255));
        int i11 = i2 + 6;
        int i12 = bArr[i11] & 255;
        int i13 = i2 + 7;
        int i14 = bArr[i13] & 255;
        int i15 = bArr[i13] & 255;
        int i16 = bArr[i2 + 8] & 255;
        if (i12 == 255 && i14 == 255 && i15 == 255 && i16 == 255) {
            u0.d.C2(0);
        } else if ((l0.c0.f13057g != i12 || l0.c0.f13058h != i14 || l0.c0.f13059i != i15 || l0.c0.f13060j != i16) && u0.b.f17342o == 0) {
            u0.d.C2(1);
            l0.c0.f13061k = 4;
            l0.b0.b(l0.c0.f13062l);
        }
        l0.c0.f13057g = i12;
        l0.c0.f13058h = i14;
        l0.c0.f13059i = i15;
        l0.c0.f13060j = i16;
        u0.d.D2(l0.c0.b1(bArr[i11] & 255));
        u0.d.E2(l0.c0.E0(bArr[i13] & 255));
        u0.d.F2(l0.c0.E0(bArr[i13] & 255));
        u0.d.G2(l0.c0.b1(bArr[i2 + 9] & 255));
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f8370f);
        l0.b0.p0(this.f8371g);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 7) {
            return;
        }
        y.e.a(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 2, 61, iArr[0], iArr[1]);
        } else if (i2 == 1) {
            z.k.s(227, 2, 27, iArr[0], iArr[1]);
        } else {
            if (i2 != 1003) {
                return;
            }
            z.k.s(227, 2, -3, 1, 1);
        }
    }
}
