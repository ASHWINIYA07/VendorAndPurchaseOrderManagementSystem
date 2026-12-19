package com.spk.vendorandpurchaseordermanagementsystem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.spk.vendorandpurchaseordermanagementsystem.entity.PurchaseOrder;
import com.spk.vendorandpurchaseordermanagementsystem.entity.Vendor;
import com.spk.vendorandpurchaseordermanagementsystem.repository.PurchaseOrderRepository;
import com.spk.vendorandpurchaseordermanagementsystem.repository.VendorRepository;
import com.spk.vendorandpurchaseordermanagementsystem.service.PurchaseOrderService;
import com.spk.vendorandpurchaseordermanagementsystem.service.VendorService;

@SpringBootTest
class VendorandpurchaseordermanagementsystemApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	void vendorLookupReturnsSavedVendor() {
		VendorRepository repository = mock(VendorRepository.class);
		Vendor vendor = new Vendor();
		vendor.setVendorId(7L);
		vendor.setVendorName("Office Supplies");
		when(repository.findById(7L)).thenReturn(Optional.of(vendor));

		VendorService service = new VendorService(repository);

		assertEquals("Office Supplies", service.getVendorById(7L).getVendorName());
	}

	@Test
	void purchaseOrderCreationAssociatesVendor() {
		PurchaseOrderRepository orderRepository = mock(PurchaseOrderRepository.class);
		VendorRepository vendorRepository = mock(VendorRepository.class);
		Vendor vendor = new Vendor();
		vendor.setVendorId(3L);
		PurchaseOrder order = new PurchaseOrder();
		order.setStatus("PENDING");
		order.setTotalAmount(125.50);

		when(vendorRepository.findById(3L)).thenReturn(Optional.of(vendor));
		when(orderRepository.save(order)).thenReturn(order);

		PurchaseOrderService service = new PurchaseOrderService(orderRepository, vendorRepository);
		PurchaseOrder saved = service.createOrder(order, 3L);

		assertEquals(vendor, saved.getVendor());
		assertEquals("PENDING", saved.getStatus());
	}

	@Test
	void purchaseOrderCreationRequiresVendor() {
		PurchaseOrderRepository orderRepository = mock(PurchaseOrderRepository.class);
		VendorRepository vendorRepository = mock(VendorRepository.class);
		PurchaseOrderService service = new PurchaseOrderService(orderRepository, vendorRepository);

		assertThrows(RuntimeException.class,
				() -> service.createOrder(new PurchaseOrder(), null));
	}

}
