using demo from '../db/schema';

service OrderService {

  entity Orders as projection on demo.Orders;

  action startBatch();

}
