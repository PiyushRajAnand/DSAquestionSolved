package Questions;

public class StockPurchase {
    public static void stockBuyAndSell(int a[]) {
    	int priceBuy=a[0];int sellPrice=0;
    	int buyDate=0;int sellDate=0;
    	for(int i=1;i<a.length;i++) {
    		if(priceBuy>a[i]) {
    			priceBuy=a[i];
    			buyDate=i+1;
    		}else if(sellPrice<a[i]) {
    			sellPrice=a[i];
    			sellDate=i+1;
    		}
    	}
    	System.out.println("brought day: "+buyDate+"|sold day: "+sellDate+"|profit: "+(sellPrice-priceBuy));
    	
    }
	public static void main(String[] args) {
		int a[]= {7,1,5,3,6,4,1};
		stockBuyAndSell(a);
	}
}
