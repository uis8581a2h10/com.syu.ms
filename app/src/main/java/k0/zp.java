package k0;

import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class zp extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12984c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f12985d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 18}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 18}, new int[]{10, 26}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12986e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f12987f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f12988g = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(zp.this.f12988g);
            zp.this.f12986e = 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            zp zpVar = zp.this;
            int i2 = zpVar.f12986e - 1;
            zpVar.f12986e = i2;
            if (i2 <= 0) {
                l0.b0.p0(zpVar.f12988g);
                zp.this.f12986e = 5;
            } else {
                z.k.s(227, 129, 1, u0.b.f17301a0);
                if (u0.b.f17301a0 == 1) {
                    z.k.s(227, 144, 2, 48, 0);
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
        u0.c.f17381m.a(this.f12987f, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8832i = 0;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
        otVar.f8835l = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 != 32) {
            if (b2 != 36) {
                if (b2 == 48) {
                    st.M(new String(bArr, i2 + 2, i3 - 2));
                    return;
                } else {
                    if (b2 == 125 && (bArr[i2 + 2] & 255) == 1) {
                        int i4 = i2 + 3;
                        l0.c0.a((bArr[i4] >> 3) & 1, (bArr[i4] >> 4) & 1, 0);
                        o1.x.C(pt.f9201f, 1049, new int[]{11, bArr[i4] & 255}, null, null);
                        return;
                    }
                    return;
                }
            }
            byte b3 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(2, (b3 >> 6) & 1);
                st.z0(1, (b3 >> 7) & 1);
            } else {
                st.z0(2, (b3 >> 7) & 1);
                st.z0(1, (b3 >> 6) & 1);
            }
            st.z0(4, (b3 >> 5) & 1);
            st.z0(3, (b3 >> 4) & 1);
            st.z0(5, (b3 >> 3) & 1);
            st.z0(0, (b3 >> 2) & 1);
            return;
        }
        byte b4 = bArr[i2 + 2];
        byte b5 = bArr[i2 + 3];
        this.f12984c = b4 & 255;
        int i5 = 0;
        while (true) {
            iArr = this.f12985d;
            if (i5 >= iArr.length) {
                break;
            }
            int i6 = this.f12984c;
            if (i6 == iArr[i5][0]) {
                if (i6 == 0) {
                    break;
                }
                this.f12983b = i5;
                break;
            }
            i5++;
        }
        int i7 = b5 & 255;
        if (i7 == 1) {
            if (i5 < iArr.length) {
                l0.b0.l0(iArr[i5][1], 0);
            }
        } else if (i7 == 0) {
            int i8 = this.f12983b;
            if (i8 < iArr.length && i8 != 255) {
                l0.b0.l0(iArr[i8][1], 1);
            }
            this.f12983b = 255;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f12987f);
        l0.b0.p0(this.f12988g);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 7) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }
}
