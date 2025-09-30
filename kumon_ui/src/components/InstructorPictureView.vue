<template> 


    <div>
        <div class="row card-container">
            <div class="col instructor-card" v-for="instructor in instructors" :key="instructor.instructorId">
                <div class="instructor-info">
                
                         <div class="instructor-image">
                            <img :src="require('@/assets/a01.png')" alt="Instructor image" class="instructor-img" />
                        </div>

        		<div class="instructor-name"><a :href="'#instructor/' +  instructor.instructorId"  target="_blank" class="instructor-link">{{ instructor.name }}</a></div>
		  	        		<div class="instructor-detail">{{ instructor.expertise }}</div>
	        		<div class="instructor-detail">{{ instructor.email }}</div>
	  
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
        instructors: Array,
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

.instructor-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.instructor-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.instructor-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.instructor-info {
    margin-top: 0px;
}

.instructor-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.instructor-details p {
    margin-top: 0px;
    text-align: left;
}

.instructor-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.instructor-image {
	height: 200px;

}

.instructor-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
