package Model;

public class SinhVien {
    private String maSV;
    private String hoTen;
    private double diemDauVao;

    public SinhVien(String maSV, String hoTen, double diemDauVao) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.diemDauVao = diemDauVao;
    }

    public String getMaSV() {
        return maSV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public double getDiemDauVao() {
        return diemDauVao;
    }

    @Override
    public String toString() {
        return String.format("%-10s %-25s %.2f", maSV, hoTen, diemDauVao);
    }
}
