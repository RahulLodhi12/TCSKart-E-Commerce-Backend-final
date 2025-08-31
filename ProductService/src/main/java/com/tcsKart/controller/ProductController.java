package com.tcsKart.controller;

import com.tcsKart.bean.Product;
import com.tcsKart.bean.ProductImage;
import com.tcsKart.bean.Review;
import com.tcsKart.repository.ProductRepo;
import com.tcsKart.repository.ReviewRepo;
import com.tcsKart.Exception.ImageFormatException;
import com.tcsKart.Exception.NoProductsFoundException;
import com.tcsKart.bean.Customer;
import com.tcsKart.repository.CustomerRepo;
import com.tcsKart.repository.ProductImageRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    ProductRepo productRepo;

    @Autowired
    ReviewRepo reviewRepo;

    @Autowired
    CustomerRepo customerRepo;
    
    @Autowired
    ProductImageRepo productImageRepo;

    @GetMapping("/product")
    public List<Product> getAllProducts(){
        return productRepo.findAll();
    }

    @GetMapping("/product/name/{name}")
    public List<Product> getProductByName(@PathVariable String name){
        return productRepo.findByProductName(name);
    }

    @GetMapping("/product/category/{category}")
    public List<Product> getProductByCategory(@PathVariable String category){
        return productRepo.findByCategory(category);
    }

    @PostMapping("/admin/product")
    public void addProduct(@RequestBody Product product, @RequestParam List<String> imgUrl) throws ImageFormatException{
//        productRepo.save(product);
    	Product saveP = productRepo.save(product);
		
		for(String u: imgUrl) {
			
			if(!(u.contains(".jpg") || u.contains(".png"))) {
				System.out.println("Not uploaded..Only jpg and png format Allowed..");
				throw new ImageFormatException("Only jpg and png format Allowed..");
			}
			
			ProductImage newProductImage = new ProductImage();
			newProductImage.setProduct(saveP);
			newProductImage.setUrl(u);
			
			productImageRepo.save(newProductImage);
		}
    }

    @PutMapping("/admin/product/{productId}")
    public void updateProductByPId(@PathVariable Integer productId, @RequestBody Product product, @RequestParam String imageUrl, @RequestParam Integer imgNum) throws ImageFormatException{
//        product.setProductId(productId);
//        productRepo.save(product);
    	
    	product.setProductId(productId);
		List<ProductImage> piList = productImageRepo.findByProductProductId(product.getProductId());
		
		if(!piList.isEmpty() && imgNum<piList.size()) {			
			piList.get(imgNum).setProduct(product);
			
			if(!(imageUrl.contains(".jpg") || imageUrl.contains(".png"))) {
				System.out.println("Not uploaded..Only jpg and png format Allowed..");
				throw new ImageFormatException("Only jpg and png format Allowed..");
			}
			piList.get(imgNum).setUrl(imageUrl);
		}
		else if(piList.isEmpty() && imgNum>=0){ //first image, if imgId<0 -> then image not added.
			ProductImage newProductImage = new ProductImage(); //new Object -> first image
			newProductImage.setProduct(product);
			
			if(!(imageUrl.contains(".jpg") || imageUrl.contains(".png"))) {
				System.out.println("Not uploaded..Only jpg and png format Allowed..");
				throw new ImageFormatException("Only jpg and png format Allowed..");
			}
			newProductImage.setUrl(imageUrl);
			
			piList.add(newProductImage);
			
//			productImageRepo.save(newProductImage);
		}
		product.setProductImageList(piList);
		
		if(productRepo.findById(productId).isPresent()) {	
			productRepo.save(product);
			if(!piList.isEmpty()) productImageRepo.saveAll(piList);
			System.out.println("Update Sucess");
		}
		else {	
			throw new NoProductsFoundException();
		}
    }

    @DeleteMapping("/admin/product/{pId}")
    public void deleteProductByPId(@PathVariable Integer pId){
        productRepo.deleteById(pId);
    }

    @PostMapping("/admin/product/{id}/image")
	public void uploadProductImages(@PathVariable Integer id, @RequestParam String url) throws ImageFormatException {
    	if(!(url.contains(".jpg") || url.contains(".png"))) {
			System.out.println("Not uploaded..Only jpg and png format Allowed..");
			throw new ImageFormatException("Only jpg and png format Allowed..");
		}
		Optional<Product> product = productRepo.findById(id);
		if(product.isEmpty()) {
			System.out.println("Not uploaded..1");
			return;
		}
			
		List<ProductImage> productImageList = productImageRepo.findByProductProductId(product.get().getProductId());
		if(productImageList.isEmpty()) { //not present in ProductImage
			ProductImage newProductImage = new ProductImage(); //new Object
			newProductImage.setProduct(product.get());
			newProductImage.setUrl(url);
			
			productImageRepo.save(newProductImage);
		}
		else {
			ProductImage newProductImage = new ProductImage(); //new Object
			newProductImage.setProduct(product.get());
			newProductImage.setUrl(url);
			
			productImageList.add(newProductImage);
			
			productImageRepo.save(newProductImage);
		}
	}
    
    @PostMapping("/customer/review/{customerEmail}/{pId}")
    public void addReview(@PathVariable String customerEmail, @PathVariable Integer pId, @RequestParam String text, @RequestParam Double rating){
        Review review = new Review();
        Optional<Customer> customer = customerRepo.findByCustomerEmail(customerEmail);
        Optional<Product> product = productRepo.findById(pId);
        System.out.println(product.get().getProductName());
        System.out.println(customer.get().getCustomerEmail());
        review.setCustomer(customer.get());
        review.setProduct(product.get());
        review.setReviewText(text);
        review.setRating(rating);
        reviewRepo.save(review);
    }

}
