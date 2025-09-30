<template> 


    <div>
        <div class="row card-container">
            <div class="col admin-card" v-for="admin in admins" :key="admin.adminId">
                <div class="admin-info">
                
                         <div class="admin-image">
                            <img :src="require('@/assets/a01.png')" alt="Admin image" class="admin-img" />
                        </div>

        		<div class="admin-name"><a :href="'#admin/' +  admin.adminId"  target="_blank" class="admin-link">{{ admin.name }}</a></div>
		  	        		<div class="admin-detail">{{ admin.role }}</div>
	        		<div class="admin-detail">{{ admin.contactEmail }}</div>
	  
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
        admins: Array,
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

.admin-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.admin-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.admin-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.admin-info {
    margin-top: 0px;
}

.admin-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.admin-details p {
    margin-top: 0px;
    text-align: left;
}

.admin-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.admin-image {
	height: 200px;

}

.admin-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
