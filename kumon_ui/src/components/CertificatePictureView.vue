<template> 


    <div>
        <div class="row card-container">
            <div class="col certificate-card" v-for="certificate in certificates" :key="certificate.certificateId">
                <div class="certificate-info">
                
                         <div class="certificate-image">
                            <img :src="require('@/assets/a01.png')" alt="Certificate image" class="certificate-img" />
                        </div>

        		<div class="certificate-name"><a :href="'#certificate/' +  certificate.certificateId"  target="_blank" class="certificate-link">{{ certificate.issuanceDate }}</a></div>
		  	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        certificates: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.certificate-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.certificate-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.certificate-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.certificate-info {
    margin-top: 0px;
}

.certificate-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.certificate-details p {
    margin-top: 0px;
    text-align: left;
}

.certificate-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.certificate-image {
	height: 200px;

}

.certificate-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
