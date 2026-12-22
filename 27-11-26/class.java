// import java.util.concurrent.CompletableFuture;

// public class Main {
//     public static void main(String[] args) {
      
//       CompletableFuture<Integer> foodprice = CompletableFuture.supplyAsync(()->{
//         System.out.println("call foodd price");

//         return 500;
//       });
     
//      CompletableFuture<Double> finalprice = foodprice.thenApply(price->{
//       return price + (price * 5 /100.0);
//      });

//     //  CompletableFuture<Void> display = finalprice.thenAccept(ammount->{
//     //   System.out.println("your bill amount is "+ ammount);
//     //  });

//     CompletableFuture<Double> delivery = CompletableFuture.supplyAsync(()->{
//         System.out.println("del charges are added");

//         return 50.0;
//     });


//     CompletableFuture<Double> totalprice = finalprice.thenCombine(delivery,(food,charge)->{
         
//          return food + charge;
//     });

//     System.out.println(totalprice.join());





     

//     }
// }

// import java.util.concurrent.CompletableFuture;
// public class Main {
//      public static void main(String[] args) {
      
//        CompletableFuture<String> result = CompletableFuture.supplyAsync(()->{
         

//          return "ORDER202";
//        }).thenCompose(id->{
//          return CompletableFuture.supplyAsync(()-> {
//           return "order id is : " +id;
//          });
//        });
//        System.out.println(result.join());
//      }
// }   

import java.util.concurrent.CompletableFuture;
public class Main {
  public static void main(String[] args) {
           CompletableFuture<String> payment = CompletableFuture.supplyAsync(()->{
            System.out.println("Processing of Payment");
            int amount = 1000;

            if(amount > 500) {
              throw new RuntimeException("Payment is declined");
            }
            return "Payment is done";
           }).exceptionally(error->{
            System.out.println("Payment error occured");
            return "Try again";
           });
           System.out.println(payment.join());
           

  }
}