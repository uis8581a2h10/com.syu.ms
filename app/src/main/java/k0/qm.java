package k0;

import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class qm extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9632c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f9633d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 18}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 26}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f9634e = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            qm.a3();
        }
    }

    public static void a3() {
        if (u0.b.D != 1) {
            z.k.s(227, 192, 2, 255, 0);
            return;
        }
        int i2 = w0.d.f17791h;
        int i3 = (i2 < 65536 || i2 > 65538) ? 16 : 0;
        int i4 = w0.d.f17792i;
        z.k.s(227, 192, 5, 1, 1, i3, i4 & 255, (i4 >> 8) & 255);
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8832i = 0;
        otVar.f8830g = 0;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        st.A(this.f9634e);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 != 32) {
            if (b2 == 48) {
                st.M(new String(bArr, i2 + 2, i3 - 2));
                return;
            }
            if (b2 == 125) {
                if ((bArr[i2 + 2] & 255) != 1) {
                    return;
                }
                int i4 = i2 + 3;
                l0.c0.a((bArr[i4] >> 3) & 1, (bArr[i4] >> 4) & 1, 0);
                o1.x.C(pt.f9201f, 1049, new int[]{11, bArr[i4] & 255}, null, null);
                return;
            }
            if (b2 != 65) {
                if (b2 != 66) {
                    return;
                }
                st.z0(7, bArr[i2 + 2] & 255);
                return;
            }
            byte b3 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b3 >> 1) & 1);
                st.z0(2, (b3 >> 0) & 1);
            } else {
                st.z0(1, (b3 >> 0) & 1);
                st.z0(2, (b3 >> 1) & 1);
            }
            st.z0(3, (b3 >> 2) & 1);
            st.z0(4, (b3 >> 3) & 1);
            return;
        }
        byte b4 = bArr[i2 + 2];
        byte b5 = bArr[i2 + 3];
        this.f9632c = b4 & 255;
        int i5 = 0;
        while (true) {
            iArr = this.f9633d;
            if (i5 >= iArr.length) {
                break;
            }
            int i6 = this.f9632c;
            if (i6 == iArr[i5][0]) {
                if (i6 == 0) {
                    break;
                }
                this.f9631b = i5;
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
            int i8 = this.f9631b;
            if (i8 < iArr.length && i8 != 255) {
                l0.b0.l0(iArr[i8][1], 1);
            }
            this.f9631b = 255;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
        st.r0(this.f9634e);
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
        if (i2 == 0) {
            z.k.s(227, -125, 1, iArr[0]);
        } else {
            if (i2 != 1) {
                return;
            }
            z.k.s(227, -112, 1, iArr[0]);
        }
    }
}
