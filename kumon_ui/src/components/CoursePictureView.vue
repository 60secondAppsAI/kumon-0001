<template> 


    <div>
        <div class="row card-container">
            <div class="col course-card" v-for="course in courses" :key="course.courseId">
                <div class="course-info">
                
                         <div class="course-image">
                            <img :src="require('@/assets/a01.png')" alt="Course image" class="course-img" />
                        </div>

        		<div class="course-name"><a :href="'#course/' +  course.courseId"  target="_blank" class="course-link">{{ course.title }}</a></div>
		  	        		<div class="course-detail">{{ course.description }}</div>
	        		<div class="course-detail">{{ course.duration }}</div>
	  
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
        courses: Array,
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

.course-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.course-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.course-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.course-info {
    margin-top: 0px;
}

.course-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.course-details p {
    margin-top: 0px;
    text-align: left;
}

.course-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.course-image {
	height: 200px;

}

.course-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
