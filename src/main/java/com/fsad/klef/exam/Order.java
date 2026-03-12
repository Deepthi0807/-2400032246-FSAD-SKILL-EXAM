package com.fsad.klef.exam;

public class Order {

	  private int Id;
	  private String name;
	  private String status;
      private double amount;
      
      public Order() {}

      public int getOrderId() {
          return Id;
      }

      public void setOrderId(int orderId) {
          this.Id = Id;
      }

      public String getName() {
          return name;
      }

      public void setName(String name) {
          this.name = name;
      }

      

      public String getStatus() {
          return status;
      }

      public void setStatus(String status) {
          this.status = status;
      }

      public double getAmount() {
          return amount;
      }

      public void setAmount(double amount) {
          this.amount = amount;
      }
  }
