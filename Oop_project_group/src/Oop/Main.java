package Oop;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {
    static int userId = 1;
    static SubGuard_database db = new SubGuard_database();
    static SubGuardService service = new SubGuardService();
    static Frame frame = new Frame();
    static Pdf pdfExport = new Pdf();

    public static void main(String[] args) {
        try {
            refreshData();

            frame.btnAdd.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    try {
                        Subscription s = frame.askSubscription();
                        if (s != null) {
                            java.sql.Connection conn = null;
                            java.sql.Statement stmt = null;
                            try {
                                conn = db.getConnection();
                                stmt = conn.createStatement();
                                db.insert(stmt, s.id, userId, s.name, s.category, s.cycle, s.price, s.nextDate, s.status);
                                refreshData();
                            } catch (Exception ex) {
                                frame.showMessage("Insert error: " + ex.getMessage());
                            } finally {
                                closeQuietly(stmt, conn);
                            }
                        }
                    } catch (Exception ex) {
                        frame.showMessage("Add action error: " + ex.getMessage());
                    }
                }
            });

            frame.btnCancel.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    java.sql.Connection conn = null;
                    java.sql.Statement stmt = null;
                    try {
                        int id = frame.getSelectedId();
                        if (id == -1) {
                            frame.showMessage("Please select a row first.");
                            return;
                        }
                        conn = db.getConnection();
                        stmt = conn.createStatement();
                        db.updateStatus(stmt, id, "Cancelled");
                        refreshData();
                    } catch (Exception ex) {
                        frame.showMessage("Cancel error: " + ex.getMessage());
                    } finally {
                        closeQuietly(stmt, conn);
                    }
                }
            });

            frame.btnDelete.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    java.sql.Connection conn = null;
                    java.sql.Statement stmt = null;
                    try {
                        int id = frame.getSelectedId();
                        if (id == -1) {
                            frame.showMessage("Please select a row first.");
                            return;
                        }
                        conn = db.getConnection();
                        stmt = conn.createStatement();
                        db.softDelete(stmt, id);
                        refreshData();
                    } catch (Exception ex) {
                        frame.showMessage("Delete error: " + ex.getMessage());
                    } finally {
                        closeQuietly(stmt, conn);
                    }
                }
            });

            frame.btnRefresh.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    try {
                        refreshData();
                    } catch (Exception ex) {
                        frame.showMessage("Refresh error: " + ex.getMessage());
                    }
                }
            });

            frame.btnExport.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    java.sql.Connection conn = null;
                    java.sql.Statement stmt = null;
                    try {
                        conn = db.getConnection();
                        stmt = conn.createStatement();
                        Subscription[] subs = db.getSubscriptions(stmt, userId);
                        int count = db.lastCount;
                        double monthly = service.calculateMonthly(subs, count);
                        double yearly = service.calculateYearly(subs, count);
                        pdfExport.exportPdf("SubGuard_Report.pdf", subs, count, monthly, yearly);
                        frame.showMessage("Saved SubGuard_Report.pdf");
                    } catch (Exception ex) {
                        frame.showMessage("Export PDF error: " + ex.getMessage());
                    } finally {
                        closeQuietly(stmt, conn);
                    }
                }
            });

            frame.setVisible(true);
        } catch (Exception ex) {
            System.out.println("Startup error: " + ex.getMessage());
        }
    }

    public static void refreshData() {
        java.sql.Connection conn = null;
        java.sql.Statement stmt = null;
        try {
            conn = db.getConnection();
            stmt = conn.createStatement();
            Subscription[] subs = db.getSubscriptions(stmt, userId);
            int count = db.lastCount;
            frame.showRows(subs, count, service);
            double monthly = service.calculateMonthly(subs, count);
            double yearly = service.calculateYearly(subs, count);
            frame.showSummary(monthly, yearly);
        } catch (Exception ex) {
            frame.showMessage("Database error: " + ex.getMessage());
        } finally {
            closeQuietly(stmt, conn);
        }
    }

    private static void closeQuietly(java.sql.Statement stmt, java.sql.Connection conn) {
        try {
            if (stmt != null) {
                stmt.close();
            }
        } catch (Exception ignored) {
        }
        try {
            if (conn != null) {
                conn.close();
            }
        } catch (Exception ignored) {
        }
    }
}