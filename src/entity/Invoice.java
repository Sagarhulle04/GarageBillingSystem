package entity;

public class Invoice {

    private  int id;
    private  int customerId;
    private  int vechileId;
    private  int serviceId;

    public Invoice(int id, int customerId, int vechileId, int serviceId) {
        this.id = id;
        this.customerId = customerId;
        this.vechileId = vechileId;
        this.serviceId = serviceId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getVechileId() {
        return vechileId;
    }

    public void setVechileId(int vechileId) {
        this.vechileId = vechileId;
    }

    public int getServiceId() {
        return serviceId;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    @Override
    public String toString() {
        return "Invoice{" +
                "id=" + id +
                ", customerId=" + customerId +
                ", vechileId=" + vechileId +
                ", serviceId=" + serviceId +
                '}';
    }
}
