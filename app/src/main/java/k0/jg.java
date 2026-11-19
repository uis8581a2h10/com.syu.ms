package k0;

/* JADX INFO: loaded from: classes2.dex */
public class jg extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6830c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f6831d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 2}, new int[]{7, 12}, new int[]{10, 18}, new int[]{11, 26}, new int[]{12, 25}, new int[]{13, 67}, new int[]{14, 68}};

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8832i = 0;
        otVar.f8824a = null;
        otVar.f8828e = 0;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 != -112) {
            if (b2 != -111) {
                return;
            }
            st.z0(1, bArr[i2 + 2] & 255);
            return;
        }
        byte b3 = bArr[i2 + 2];
        byte b4 = bArr[i2 + 3];
        this.f6830c = b3 & 255;
        int i4 = 0;
        while (true) {
            iArr = this.f6831d;
            if (i4 >= iArr.length) {
                break;
            }
            int i5 = this.f6830c;
            if (i5 == iArr[i4][0]) {
                if (i5 == 0) {
                    break;
                }
                this.f6829b = i4;
                break;
            }
            i4++;
        }
        int i6 = b4 & 255;
        if (i6 == 1) {
            if (i4 < iArr.length) {
                l0.b0.l0(iArr[i4][1], 0);
            }
        } else if (i6 == 0) {
            int i7 = this.f6829b;
            if (i7 < iArr.length && i7 != 255) {
                l0.b0.l0(iArr[i7][1], 1);
            }
            this.f6829b = 255;
        }
    }

    @Override // k0.nt
    public void W2() {
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 2) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }
}
