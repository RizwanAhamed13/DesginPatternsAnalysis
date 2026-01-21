package util;

import java.util.HashMap;
import java.util.Map;

/**
 * System configuration utility - Singleton Pattern.
 * Part of Util layer - provides system-wide configuration.
 * Thread-safe implementation using Bill Pugh Singleton Design.
 */
public class SystemConfig {
    
    private Map<String, String> configSettings;
    private double basePricePerKm;
    private String databaseUrl;
    private int maxBookingsPerUser;
    private boolean maintenanceMode;

    private SystemConfig() {
        configSettings = new HashMap<>();
        initializeDefaultConfig();
    }

    private static class SingletonHelper {
        private static final SystemConfig INSTANCE = new SystemConfig();
    }

    public static SystemConfig getInstance() {
        return SingletonHelper.INSTANCE;
    }

    private void initializeDefaultConfig() {
        basePricePerKm = 0.5;
        databaseUrl = "jdbc:mysql://localhost:3306/railwaydb";
        maxBookingsPerUser = 10;
        maintenanceMode = false;

        configSettings.put("app.name", "Railway Booking System");
        configSettings.put("app.version", "1.0.0");
        configSettings.put("payment.gateway", "RazorPay");
        configSettings.put("cancellation.charges", "10%");
    }

    // Getters and Setters
    public double getBasePricePerKm() {
        return basePricePerKm;
    }

    public void setBasePricePerKm(double basePricePerKm) {
        this.basePricePerKm = basePricePerKm;
    }

    public String getDatabaseUrl() {
        return databaseUrl;
    }

    public void setDatabaseUrl(String databaseUrl) {
        this.databaseUrl = databaseUrl;
    }

    public int getMaxBookingsPerUser() {
        return maxBookingsPerUser;
    }

    public void setMaxBookingsPerUser(int maxBookingsPerUser) {
        this.maxBookingsPerUser = maxBookingsPerUser;
    }

    public boolean isMaintenanceMode() {
        return maintenanceMode;
    }

    public void setMaintenanceMode(boolean maintenanceMode) {
        this.maintenanceMode = maintenanceMode;
    }

    public String getConfigSetting(String key) {
        return configSettings.getOrDefault(key, "");
    }

    public void setConfigSetting(String key, String value) {
        configSettings.put(key, value);
    }

    public double calculateDistancePrice(double distanceKm) {
        return distanceKm * basePricePerKm;
    }

    @Override
    public String toString() {
        return "SystemConfig{" +
                "basePricePerKm=" + basePricePerKm +
                ", maxBookingsPerUser=" + maxBookingsPerUser +
                ", maintenanceMode=" + maintenanceMode +
                ", settings=" + configSettings.size() +
                '}';
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("Singleton instance cannot be cloned");
    }
}
