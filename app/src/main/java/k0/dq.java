package k0;

import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class dq extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4506c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f4507d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{5, 18}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 18}, new int[]{10, 26}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4508e = false;

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 0;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8832i = 0;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 != 32) {
            if (b2 == 38) {
                if (this.f4508e) {
                    return;
                }
                st.i(bArr[i2 + 2], bArr[i2 + 3], false, 540);
                return;
            }
            if (b2 != 125) {
                return;
            }
            int i4 = bArr[i2 + 2] & 255;
            if (i4 == 1) {
                if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                    int i5 = i2 + 3;
                    l0.c0.b((bArr[i5] >> 3) & 1, (bArr[i5] >> 4) & 1, 0);
                    return;
                } else {
                    int i6 = i2 + 3;
                    l0.c0.a((bArr[i6] >> 3) & 1, (bArr[i6] >> 4) & 1, 0);
                    return;
                }
            }
            if (i4 == 3) {
                int i7 = ((bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280)) / 100;
                st.z0(1031, i7);
                o1.x.C(pt.f9201f, 1049, new int[]{1, i7}, null, null);
                return;
            } else {
                if (i4 != 8) {
                    return;
                }
                st.i(bArr[i2 + 3], bArr[i2 + 4], true, 540);
                this.f4508e = true;
                return;
            }
        }
        byte b3 = bArr[i2 + 2];
        byte b4 = bArr[i2 + 3];
        this.f4506c = b3 & 255;
        int i8 = 0;
        while (true) {
            iArr = this.f4507d;
            if (i8 >= iArr.length) {
                break;
            }
            int i9 = this.f4506c;
            if (i9 == iArr[i8][0]) {
                if (i9 == 0) {
                    break;
                }
                this.f4505b = i8;
                break;
            }
            i8++;
        }
        int i10 = b4 & 255;
        if (i10 == 1) {
            if (i8 < iArr.length) {
                l0.b0.l0(iArr[i8][1], 0);
            }
        } else if (i10 == 0) {
            int i11 = this.f4505b;
            if (i11 < iArr.length && i11 != 255) {
                l0.b0.l0(iArr[i11][1], 1);
            }
            this.f4505b = 255;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }
}
