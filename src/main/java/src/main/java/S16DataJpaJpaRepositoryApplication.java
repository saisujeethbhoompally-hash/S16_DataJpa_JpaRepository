package src.main.java;

import java.util.Arrays;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import src.main.java.entity.UserEntity;
import src.main.java.repository.ICustJpaRepository;

@SpringBootApplication
public class S16DataJpaJpaRepositoryApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext cac=SpringApplication.run(S16DataJpaJpaRepositoryApplication.class, args);
		
		ICustJpaRepository icjr=cac.getBean(ICustJpaRepository.class);
		
	/*	UserEntity use=new UserEntity();
		use.setAge(66);
		use.setGender("MALE");
		use.setName("Bhoompally Padma Rao");
		use.setPhoneNumber(9440880655l);
		use.setUserID(4);
		
		// icjr.save(use);
		
		UserEntity use1=new UserEntity();
		use1.setAge(07);
		use1.setGender("MALE");
		use1.setName("Bhoompally Ayansh Chary");
		use1.setPhoneNumber(9160044400l);
		use1.setUserID(3);
		
		UserEntity use2=new UserEntity();
		use2.setAge(60);
		use2.setGender("FEMALE");
		use2.setName("Bhoompally Roopa Rani");
		use2.setPhoneNumber(9490803655l);
		use2.setUserID(5);
		
		UserEntity use3=new UserEntity();
		use3.setAge(33);
		use3.setGender("FEMALE");
		use3.setName("Bhoompally Pallavi");
		use3.setPhoneNumber(9491844400l);
		use3.setUserID(2);
		
		UserEntity use4=new UserEntity();
		use4.setAge(36);
		use4.setGender("MALE");
		use4.setName("Bhoompally Padma Rao Sai Sujeeth Chary");
		use4.setPhoneNumber(9160009996l);
		use4.setUserID(1);
		*/
		//icjr.saveAll(Arrays.asList(use,use1,use2,use3,use4));
		
		// Optional opt=icjr.findById(1);
		// System.out.println(opt);
		
		// List lft=icjr.findAllById(Arrays.asList(4,5));
		// lft.forEach(UserEntity->{System.out.println(UserEntity);});
		
	//	List<UserEntity> lfta=icjr.findAll();
	//	for (UserEntity ue: lfta) {
	//		System.out.println(ue);
	//	}
		
	//	icjr.deleteById(1);
	//	icjr.deleteAllById(Arrays.asList(2));
	//	icjr.deleteAll();
		 
	//	 icjr.delete(use1);
	//	icjr.deleteAll(Arrays.asList(use,use2));
		
	//	List<UserEntity> ld= icjr.findAll(Sort.by("age").descending());
	//	ld.forEach(UserEntity->{System.out.println(UserEntity);});
		
	// List<UserEntity> lpr=	icjr.findAll(PageRequest.of(0, 2)).getContent();
	// for (UserEntity uet:lpr) {
	//	System.out.println(uet);
	// }
		
		UserEntity use5=new UserEntity();
		use5.setGender("MALE");
		Example<UserEntity> ex=Example.of(use5);
		List<UserEntity> lue=icjr.findAll(ex);
		lue.forEach(UserEntity->{System.out.println(UserEntity + " In Approach - 1 ");});
		
		for(UserEntity ut:lue) {
			System.out.println(ut + " In Approach - 2 ");
		}
	}

}
