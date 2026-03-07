package customer.my_cap_app;

import cds.gen.catalogservice.Books;
import cds.gen.catalogservice.Books_;
import cds.gen.catalogservice.CatalogService_;
import com.sap.cds.services.handler.EventHandler;
import com.sap.cds.services.handler.annotations.After;
import com.sap.cds.services.handler.annotations.ServiceName;
import org.springframework.stereotype.Component;

import java.util.stream.Stream;

@Component
@ServiceName(CatalogService_.CDS_NAME)
public class CatalogServiceHandler implements EventHandler {

    @After(event = "READ", entity = Books_.CDS_NAME)
    public void afterReadBooks(Stream<Books> books) {
        books.forEach(book -> {
            book.setTitle(book.getTitle() + " (Checked by Java)");
        });
    }
}