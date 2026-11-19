package l0;

import k0.nt;
import k0.pt;

/* JADX INFO: loaded from: classes2.dex */
public class i extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f13108c = new byte[1024];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13109d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13110e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13111f = 0;

    @Override // l0.a
    public void b(byte[] bArr) {
        int i2;
        int i3;
        int i4;
        super.b(bArr);
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        if (this.f13109d + bArr.length > 1024) {
            this.f13109d = 0;
            this.f13110e = 0;
            this.f13111f = 0;
        }
        System.arraycopy(bArr, 0, this.f13108c, this.f13109d, bArr.length);
        int length = this.f13109d + bArr.length;
        this.f13109d = length;
        int i5 = this.f13111f;
        if (i5 != 0) {
            if (i5 >= length) {
                return;
            }
            byte b2 = this.f13108c[1];
            int i6 = 2;
            while (true) {
                i4 = this.f13111f;
                if (i6 >= i4) {
                    break;
                }
                b2 = (byte) (b2 + this.f13108c[i6]);
                i6++;
            }
            if (((byte) (~b2)) == this.f13108c[i4]) {
                g();
                pt.f9197d.U2(this.f13108c, 1, this.f13111f - 1);
                this.f13110e = this.f13111f + 1;
            } else {
                this.f13110e = 1;
            }
            this.f13111f = 0;
        }
        int i7 = this.f13109d - 2;
        while (true) {
            i2 = this.f13110e;
            if (i2 >= i7) {
                break;
            }
            byte[] bArr2 = this.f13108c;
            if (bArr2[i2] == -86) {
                int i8 = bArr2[i2 + 2] & 255;
                this.f13111f = i8;
                if (i8 > 512) {
                    this.f13111f = 0;
                } else {
                    int i9 = i8 + i2 + 2;
                    this.f13111f = i9;
                    if (i9 >= this.f13109d) {
                        this.f13111f = i9 - i2;
                        break;
                    }
                    byte b3 = bArr2[i2 + 1];
                    int i10 = i2 + 2;
                    while (true) {
                        i3 = this.f13111f;
                        if (i10 >= i3) {
                            break;
                        }
                        b3 = (byte) (b3 + this.f13108c[i10]);
                        i10++;
                    }
                    if (((byte) (~b3)) == this.f13108c[i3]) {
                        g();
                        nt ntVar = pt.f9197d;
                        byte[] bArr3 = this.f13108c;
                        int i11 = this.f13110e;
                        ntVar.U2(bArr3, i11 + 1, (this.f13111f - i11) - 1);
                        this.f13110e = this.f13111f;
                    } else {
                        this.f13110e++;
                    }
                    this.f13111f = 0;
                }
            }
            this.f13110e++;
        }
        if (i2 != 0) {
            int i12 = this.f13109d - i2;
            this.f13109d = i12;
            if (i12 > 0) {
                byte[] bArr4 = this.f13108c;
                System.arraycopy(bArr4, i2, bArr4, 0, i12);
            }
            this.f13110e = 0;
        }
    }

    @Override // l0.a
    public void f(int... iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        iArr2[0] = 233;
        for (int i2 = 1; i2 < length; i2++) {
            iArr2[i2] = iArr[i2];
        }
        a.d(iArr2);
    }

    public void g() {
        a.d(233, 255);
    }
}
