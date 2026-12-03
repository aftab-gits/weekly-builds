
public class InsufficeientStockException extends  RuntimeException {

    public InsufficeientStockException(String name,int id, int quantity){
        super("Product of id "+ id+"Of name "+ name +" has insuffient stock in inventory There fore use less quantity than  "+ quantity);

    }
}
