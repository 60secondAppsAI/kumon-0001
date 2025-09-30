<template> 


    <div>
        <div class="row card-container">
            <div class="col parent-card" v-for="parent in parents" :key="parent.parentId">
                <div class="parent-info">
                
                         <div class="parent-image">
                            <img :src="require('@/assets/a01.png')" alt="Parent image" class="parent-img" />
                        </div>

        		<div class="parent-name"><a :href="'#parent/' +  parent.parentId"  target="_blank" class="parent-link">{{ parent.name }}</a></div>
		  	        		<div class="parent-detail">{{ parent.contactNumber }}</div>
	        		<div class="parent-detail">{{ parent.email }}</div>
	  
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
        parents: Array,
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

.parent-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.parent-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.parent-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.parent-info {
    margin-top: 0px;
}

.parent-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.parent-details p {
    margin-top: 0px;
    text-align: left;
}

.parent-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.parent-image {
	height: 200px;

}

.parent-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
